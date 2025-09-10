export interface Institution {
  id: number;
  name: string;
  address: string;
  website?: string;
  websiteUrl?: string;
  institutionCode?: string;
  institutionType?: InstitutionType;
  city?: string;
  state?: string;
  country?: string;
  postalCode?: string;
  establishedYear?: number;
  accreditation?: string;
}

export enum InstitutionType {
  UNIVERSITY = 'UNIVERSITY',
  COLLEGE = 'COLLEGE',
  RESEARCH_INSTITUTE = 'RESEARCH_INSTITUTE',
  GOVERNMENT_AGENCY = 'GOVERNMENT_AGENCY',
  PRIVATE_COMPANY = 'PRIVATE_COMPANY',
  NON_PROFIT = 'NON_PROFIT'
}

export interface ResearchArea {
  id: number;
  name: string;
  description: string;
  areaCode?: string;
  parentArea?: string;
  keywords?: string;
  isActive?: boolean;
}

export interface ChairProfile {
  id?: number;
  profilePictureUrl?: string;
  socialLinkedin?: string;
  socialTwitter?: string;
  socialOrcid?: string;
  dateOfBirth?: string;
  nationality?: string;
  resumeUrl?: string;
  publicationsCount?: number;
  awardsReceived?: string;
}

export interface Conference {
  id?: number;
  name: string;
  location: string;
  startDate: string;
  endDate: string;
  description?: string;
  website?: string;
  conferenceCode?: string;
  programChairId?: number;
  status?: ConferenceStatus;
  maxParticipants?: number;
  registrationFee?: number;
}

export enum ConferenceStatus {
  PLANNED = 'PLANNED',
  ANNOUNCED = 'ANNOUNCED',
  REGISTRATION_OPEN = 'REGISTRATION_OPEN',
  REGISTRATION_CLOSED = 'REGISTRATION_CLOSED',
  ONGOING = 'ONGOING',
  COMPLETED = 'COMPLETED',
  CANCELLED = 'CANCELLED'
}

export interface Committee {
  id?: number;
  name: string;
  description: string;
  establishedDate?: string;
  formationDate?: string;
  dissolutionDate?: string;
  committeeCode?: string;
  committeeType?: CommitteeType;
  isActive?: boolean;
  meetingFrequency?: string;
}

export enum CommitteeType {
  TECHNICAL = 'TECHNICAL',
  ORGANIZING = 'ORGANIZING',
  REVIEW = 'REVIEW',
  ADVISORY = 'ADVISORY',
  STEERING = 'STEERING',
  EDITORIAL = 'EDITORIAL'
}

export interface ProgramChair {
  id?: number;
  chairId?: string;  // Backend field name
  emailId: string;   // Backend field name
  name: string;
  phoneNo: string;   // Backend field name
  affiliation: string;
  yearsOfExperience?: number;
  specialization?: string;
  bio?: string;
  isActive?: boolean;
  chairProfile?: ChairProfile;
  conferences?: Conference[];
  committees?: Committee[];
  institution?: Institution;
  researchAreas?: ResearchArea[];
}
