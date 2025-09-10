

import { ResearchAreaListComponent } from './components/research-area/research-area-list.component';
import { Routes } from '@angular/router';
import { InstitutionListComponent } from './components/institution/institution-list.component';
import { ConferenceListComponent } from './components/conference/conference-list.component';
import { CommitteeListComponent } from './components/committee/committee-list.component';
import { ChairListComponent } from './components/program-chair/chair-list/chair-list.component';
import { ChairFormComponent } from './components/program-chair/chair-form/chair-form.component';
import { ChairDetailComponent } from './components/program-chair/chair-detail/chair-detail.component';

export const routes: Routes = [
	{ path: 'program-chairs', component: ChairListComponent },
	{ path: 'program-chairs/new', component: ChairFormComponent },
	{ path: 'program-chairs/:id', component: ChairDetailComponent },
	{ path: 'institutions', component: InstitutionListComponent },
	{ path: 'committees', component: CommitteeListComponent },
	{ path: 'conferences', component: ConferenceListComponent },
	{ path: 'research-areas', component: ResearchAreaListComponent },
	{ path: '', redirectTo: 'program-chairs', pathMatch: 'full' }
];
