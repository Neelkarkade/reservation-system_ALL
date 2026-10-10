import React, { createContext, useContext, useMemo, useState, ReactNode } from "react";

export type AuthUser = {
  token: string;
  userId: number;
  name: string;
  email: string;
  role: "USER" | "ADMIN";
};

type AuthContextValue = {
  user: AuthUser | null;
  login: (user: AuthUser) => void;
  logout: () => void;
};

const KEY = "reservation.auth";

function readStored(): AuthUser | null {
  const raw = localStorage.getItem(KEY);
  if (raw) {
    try {
      return JSON.parse(raw) as AuthUser;
    } catch {
      localStorage.removeItem(KEY);
    }
  }
  const token = localStorage.getItem("token");
  if (!token) return null;
  return {
    token,
    userId: Number(localStorage.getItem("userId") || 0),
    name: localStorage.getItem("name") || "",
    email: localStorage.getItem("email") || "",
    role: (localStorage.getItem("role") as AuthUser["role"]) || "USER",
  };
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined);

export const AuthProvider: React.FC<{ children: ReactNode }> = ({ children }) => {
  const [user, setUser] = useState<AuthUser | null>(() => readStored());

  const value = useMemo<AuthContextValue>(
    () => ({
      user,
      login: (next) => {
        setUser(next);
        localStorage.setItem(KEY, JSON.stringify(next));
        localStorage.setItem("token", next.token);
        localStorage.setItem("userId", String(next.userId));
        localStorage.setItem("name", next.name);
        localStorage.setItem("email", next.email);
        localStorage.setItem("role", next.role);
      },
      logout: () => {
        setUser(null);
        localStorage.removeItem(KEY);
        localStorage.removeItem("token");
        localStorage.removeItem("userId");
        localStorage.removeItem("name");
        localStorage.removeItem("email");
        localStorage.removeItem("role");
      },
    }),
    [user]
  );

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
};

export function useAuth(): AuthContextValue {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error("useAuth must be used inside AuthProvider");
  return ctx;
}
