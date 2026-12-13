import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { HomeComponent } from './pages/home/home.component';
import { NotFoundComponent } from './pages/not-found/not-found.component';
import { CountryComponent } from "./pages/country/country.component";
import { MedalChartComponent } from './components/medal-chart/medal-chart.component';
import { CountryCardComponent } from './components/country-card/country-card.component';
import { CountryChartComponent } from './components/country-chart/country-chart.component';
import { HeaderComponent } from './components/header/header.component';


@NgModule({
  declarations: [AppComponent, HomeComponent, NotFoundComponent, CountryComponent,
    MedalChartComponent, CountryCardComponent, CountryChartComponent],
  imports: [BrowserModule, AppRoutingModule, HeaderComponent],
  bootstrap: [AppComponent],
})
export class AppModule { }
