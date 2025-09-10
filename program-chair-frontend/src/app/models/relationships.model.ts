// Committee
export interface Committee {
	id?: number;
	name: string;
	committeeCode?: string;
	description?: string;
	formationDate?: string; // ISO date string
	dissolutionDate?: string; // ISO date string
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

// Conference
export interface Conference {
	id?: number;
	name: string;
	conferenceCode?: string;
	startDate?: string; // ISO date string
	endDate?: string; // ISO date string
	location?: string;
	description?: string;
	maxParticipants?: number;
	registrationFee?: number;
	status?: ConferenceStatus;
	programChairId?: number;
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

// ResearchArea
export interface ResearchArea {
	id?: number;
	name: string;
	areaCode?: string;
	description?: string;
	parentArea?: string;
	keywords?: string;
	isActive?: boolean;
}

export interface Institution {
	id?: number;
	name: string;
	institutionCode?: string;
	institutionType?: InstitutionType;
	address?: string;
	city?: string;
	state?: string;
	country?: string;
	postalCode?: string;
	websiteUrl?: string;
	establishedYear?: number;
	accreditation?: string;
	// programChairs?: ProgramChair[]; // Uncomment if ProgramChair model is defined
}

export enum InstitutionType {
	UNIVERSITY = 'UNIVERSITY',
	COLLEGE = 'COLLEGE',
	RESEARCH_INSTITUTE = 'RESEARCH_INSTITUTE',
	GOVERNMENT_AGENCY = 'GOVERNMENT_AGENCY',
	PRIVATE_COMPANY = 'PRIVATE_COMPANY',
	NON_PROFIT = 'NON_PROFIT'
}
