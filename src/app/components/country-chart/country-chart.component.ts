import { Component, Input, OnInit } from '@angular/core';
import { Chart } from 'chart.js/auto';

@Component({
  selector: 'app-country-chart',
  templateUrl: './country-chart.component.html',
  styleUrl: './country-chart.component.scss'
})
export class CountryChartComponent implements OnInit {
  @Input() years: number[] = [];
  @Input() medals: number[] = [];


  ngOnInit(): void {
    new Chart('countryChart', {
      type: 'line',
      data: {
        labels: this.years,
        datasets: [{
          data: this.medals,
          backgroundColor: '#0b868f',
        }],
      },
      options: {
        aspectRatio: 2.5,
        plugins: {
          legend: {
            display: false,
          },
        },
        scales: {
          x: {
            title: {
              display: true,
              text: 'Dates',
            },
          },
        },
      },
    });
  }
}
