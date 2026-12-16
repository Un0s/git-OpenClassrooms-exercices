import type { ArcElement, Plugin } from 'chart.js';

export const countryLabelsPlugin: Plugin<'pie'> = {
  id: 'countryLabels',
  afterDatasetsDraw(chart) {
    const dataset = chart.data.datasets[0];
    if (!dataset) {
      return;
    }

    const context = chart.ctx;
    context.save();
    context.font = '15px system-ui, sans-serif';
    context.textBaseline = 'middle';

    chart.getDatasetMeta(0).data.forEach((element, index) => {
      const label = chart.data.labels?.[index];
      if (typeof label !== 'string') {
        return;
      }

      const arc = element as ArcElement;
      const angle = (arc.startAngle + arc.endAngle) / 2;
      const side = Math.cos(angle) >= 0 ? 1 : -1;
      const y = arc.y + Math.sin(angle) * arc.outerRadius;
      const startX = arc.x + side * Math.abs(Math.cos(angle) * arc.outerRadius);
      const labelWidth = context.measureText(label).width;
      const desiredLabelX = startX + side * 52;
      const labelX = side === 1
        ? Math.min(desiredLabelX, chart.width - labelWidth - 4)
        : Math.max(desiredLabelX, labelWidth + 4);
      const lineEndX = side === 1 ? labelX - 6 : labelX + 6;
      const background = Array.isArray(dataset.backgroundColor)
        ? dataset.backgroundColor[index]
        : dataset.backgroundColor;

      context.strokeStyle = typeof background === 'string' ? background : '#666';
      context.lineWidth = 1.75;
      context.beginPath();
      context.moveTo(startX, y);
      context.lineTo(lineEndX, y);
      context.stroke();

      context.fillStyle = '#222';
      context.textAlign = side === 1 ? 'left' : 'right';
      context.fillText(label, labelX, y);
    });

    context.restore();
  },
};
