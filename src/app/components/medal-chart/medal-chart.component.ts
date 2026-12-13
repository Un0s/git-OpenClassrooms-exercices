import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import Chart from 'chart.js/auto';

@Component({
  selector: 'app-medal-chart',
  templateUrl: './medal-chart.component.html',
  styleUrl: './medal-chart.component.scss',
})
export class MedalChartComponent implements OnInit {
  @Input() countryIds: number[] = [];
  @Input() countries: string[] = [];
  @Input() medals: number[] = [];
  @Output() countrySelected = new EventEmitter<number>();

  ngOnInit(): void {
    const pieChart = new Chart('DashboardPieChart', {
      type: 'pie',
      data: {
        labels: this.countries,
        datasets: [{
          label: 'Medals',
          data: this.medals,
          backgroundColor: ['#0b868f', '#adc3de', '#7a3c53', '#8f6263', 'orange', '#94819d'],
          hoverOffset: 4,
        }],
      },
      options: {
        aspectRatio: 2.5,
        onClick: (event) => {
          if (event.native) {
            const points = pieChart.getElementsAtEventForMode(
              event.native,
              'point',
              { intersect: true },
              true
            );
            if (points.length === 0) {
              return;
            }
            const countryId = this.countryIds[points[0].index];

            if (countryId !== undefined) {
              this.countrySelected.emit(countryId);
            }
          }
        },
      },
    });
  }
}