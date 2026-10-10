import axios from "axios";
import API from "./TS.axios";

export type TransportMode = "BUS" | "TRAIN" | "FLIGHT";
export type TripStatus = "ACTIVE" | "CANCELLED";
export type SeatStatus = "AVAILABLE" | "HELD" | "BOOKED";
export type ReservationStatus = "PENDING_PAYMENT" | "BOOKED" | "CANCELLED";

export interface AuthResponse {
  token: string;
  userId: number;
  name: string;
  email: string;
  role: "USER" | "ADMIN";
}

export interface Seat {
  id: number;
  seatNumber: string;
  seatClass: string;
  status: SeatStatus;
}

export interface Trip {
  id: number;
  mode: TransportMode;
  operatorName: string;
  tripCode: string;
  source: string;
  destination: string;
  departureAt: string;
  arrivalAt: string;
  fare: number;
  seatCapacity: number;
  availableSeats: number;
  status: TripStatus;
  seats?: Seat[];
}

export interface Reservation {
  id: number;
  tripId: number;
  seatId: number;
  passengerName: string;
  status: ReservationStatus;
  pnr: string;
  travelDate: string;
  mode: TransportMode;
  operatorName: string;
  tripCode: string;
  source: string;
  destination: string;
  departureAt: string;
  seatNumber: string;
  fare: number;
}

export interface Payment {
  id: number;
  reservationId: number;
  amount: number;
  method: string;
  status: string;
  reference: string;
  pnr: string;
}

export interface UserProfile {
  id: number;
  name: string;
  email: string;
  phone?: string;
  role?: string;
}

export interface NotificationItem {
  id: number;
  message: string;
  readFlag: boolean;
  createdAt: string;
}

export interface TripRequest {
  mode: TransportMode;
  operatorName: string;
  tripCode: string;
  source: string;
  destination: string;
  departureAt: string;
  arrivalAt: string;
  fare: number;
  seatCapacity: number;
}

export function apiError(err: unknown): string {
  if (axios.isAxiosError(err)) {
    const data = err.response?.data as { message?: string } | undefined;
    return data?.message || err.message || "Request failed";
  }
  return "Something went wrong";
}

export const loginUser = (data: { email: string; password: string }) =>
  API.post<AuthResponse>("/auth/login", data);

export const registerUser = (data: {
  name: string;
  email: string;
  password: string;
  phone?: string;
}) => API.post<AuthResponse>("/auth/register", data);

export const searchTrips = (params: {
  mode?: string;
  source?: string;
  destination?: string;
  date?: string;
}) => {
  const cleaned = Object.fromEntries(
    Object.entries(params).filter(([, value]) => value)
  );
  return API.get<Trip[]>("/trips/search", { params: cleaned });
};

export const getTrip = (id: number) => API.get<Trip>(`/trips/${id}`);

export const bookReservation = (data: {
  tripId: number;
  seatId: number;
  passengerName: string;
}) => API.post<Reservation>("/reservations", data);

export const getMyReservations = () => API.get<Reservation[]>("/reservations/me");

export const cancelReservation = (id: number) =>
  API.post<Reservation>(`/reservations/${id}/cancel`);

export const simulatePayment = (data: { reservationId: number; cardLast4?: string }) =>
  API.post<Payment>("/payments/simulate", data);

export const getMyProfile = () => API.get<UserProfile>("/users/me");

export const updateMyProfile = (data: { name: string; phone?: string }) =>
  API.put<UserProfile>("/users/me", data);

export const getMyNotifications = () => API.get<NotificationItem[]>("/notifications/me");

export const markNotificationRead = (id: number) => API.post(`/notifications/${id}/read`);

export const adminListTrips = () => API.get<Trip[]>("/admin/trips");

export const adminCreateTrip = (data: TripRequest) => API.post<Trip>("/admin/trips", data);

export const adminCancelTrip = (id: number) => API.delete(`/admin/trips/${id}`);

export const adminListReservations = () => API.get<Reservation[]>("/admin/reservations");
