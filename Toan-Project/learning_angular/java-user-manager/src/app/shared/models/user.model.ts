export interface User {
  id: string;          
  createdAt: number;   
  name: string;
  avatar: string;
  email: string;
  phone_number: string;
  role: string;
  password?: string;
}