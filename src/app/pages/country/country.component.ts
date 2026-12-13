import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { HeaderKpi } from 'src/app/components/header/header-kpi';
import { DataService } from 'src/app/services/data.service';


@Component({
  selector: 'app-country',
  templateUrl: './country.component.html',
  styleUrls: ['./country.component.scss']
})
export class CountryComponent implements OnInit {
  kpis: HeaderKpi[] = [];
  chartYears: number[] = [];
  chartMedals: number[] = [];

  public titlePage: string = '';
  public error!: string;


  constructor(private route: ActivatedRoute,
    private dataService: DataService
  ) {
  }

  ngOnInit() {
    this.error = '';

    try {
      const data = this.dataService.getOlympicData();

      if (data.length === 0) {
        this.error = 'Aucune donnée olympique n’est disponible.';
        return;
      }

      const idParam = this.route.snapshot.paramMap.get('id');
      const countryId = Number(idParam);
      const selectedCountry =
        idParam !== null && Number.isInteger(countryId)
          ? this.dataService.getOlympicData().find(country => country.id === countryId)
          : undefined;

      if (!selectedCountry) {
        this.error = `Aucun pays trouvé pour l'identifiant "${idParam ?? ''}".`;
        return;
      }

      this.titlePage = selectedCountry.country;
      const participations = selectedCountry.participations;
      this.chartYears = selectedCountry.participations.map(
        participation => participation.year
      );
      this.chartMedals = selectedCountry.participations.map(
        participation => participation.medalsCount
      );

      this.kpis = [
        { label: 'Number of entries', value: participations.length },
        {
          label: 'Total number of medals',
          value: participations.reduce(
            (total, participation) => total + participation.medalsCount,
            0
          ),
        },
        {
          label: 'Total number of athletes',
          value: participations.reduce(
            (total, participation) => total + participation.athleteCount,
            0
          ),
        },
      ];
    } catch (error: unknown) {
      console.error('Country data loading failed', error);
      this.error = 'Impossible de charger les informations du pays. Réessayez plus tard.';
    }
  }
}