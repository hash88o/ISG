export interface ChairProfile {
  id: number;
  bio: string;
  expertise: string;
  // Add more fields as needed
}

export interface Conference {
  id: number;
  name: string;
  location: string;
  date: string;
  // Add more fields as needed
}

export interface Committee {
  id: number;
  name: string;
  description: string;
  // Add more fields as needed
}

export interface ProgramChair {
  chair_id: number;
  email_id: string;
  name: string;
  phone_no: string;
  affiliation: string;
  profile?: ChairProfile;
  conferences?: Conference[];
  committees?: Committee[];
}
