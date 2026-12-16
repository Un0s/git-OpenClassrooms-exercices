import { Component, EventEmitter, Input, OnDestroy, OnInit, Output } from '@angular/core';
import Chart from 'chart.js/auto';
import type { Chart as ChartInstance, ChartEvent } from 'chart.js';
import { countryLabelsPlugin } from './country-labels.plugin';

@Component({
  selector: 'app-medal-chart',
  templateUrl: './medal-chart.component.html',
  styleUrl: './medal-chart.component.scss',
})
export class MedalChartComponent implements OnInit, OnDestroy {
  @Input() countryIds: number[] = [];
  @Input() countries: string[] = [];
  @Input() medals: number[] = [];
  @Output() countrySelected = new EventEmitter<number>();

  private chart: ChartInstance<'pie', number[], string> | undefined;

  ngOnInit(): void {
    this.chart = new Chart<'pie', number[], string>('DashboardPieChart', {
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
        plugins: {
          legend: {
            display: false,
          },
        },
        onClick: (event) => {
          this.selectCountry(event);
        },
      },
      plugins: [countryLabelsPlugin],
    });
  }

  ngOnDestroy(): void {
    this.chart?.destroy();
  }

  private selectCountry(event: ChartEvent): void {
    if (!event.native || !this.chart) {
      return;
    }

    const points = this.chart.getElementsAtEventForMode(
      event.native,
      'point',
      { intersect: true },
      true
    );
    const countryId = points.length > 0
      ? this.countryIds[points[0].index]
      : undefined;

    if (countryId !== undefined) {
      this.countrySelected.emit(countryId);
    }
  }
}