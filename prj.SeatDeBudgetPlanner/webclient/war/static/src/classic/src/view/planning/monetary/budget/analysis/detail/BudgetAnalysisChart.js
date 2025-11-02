/**
 * TODO - add description
 *
 * @author jaroslav.rulisek
 * @since 20.04.2021
 */


Ext.define('SDBP.view.planning.monetary.budget.analysis.detail.BudgetAnalysisChart', {
	extend: 'Ext.chart.CartesianChart',
	alias: 'widget.sdbpBudgetAnalysisChart',

	requires: [
		'BC.utils.NumberUtils',
		'Ext.chart.axis.Category',
		'Ext.chart.axis.Numeric',
		'Ext.chart.series.Bar'
	],
	uses: [
		'BC.utils.CommonUtils',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisChartValueOTOModel'
	],

	width: '100%',
	flipXY: true,
	animation: true,
	border: false,
	axes: [{
		type: 'numeric',
		position: 'bottom',
		fields: [SDBP.modelGen.budget.analysis.BudgetAnalysisChartValueOTOModel.metadata.targetValue.name, SDBP.modelGen.budget.analysis.BudgetAnalysisChartValueOTOModel.metadata.sourceValue.name],
		minimum: 0,
		label: {
			font: '11px arial, tahoma, helvetica',
			color: '#3c3947',
			text: 'Aaaa',
		},
		renderer: 'onNumericRender'
	}, {
		type: 'category',
		position: 'left',
		fields: [SDBP.modelGen.budget.analysis.BudgetAnalysisChartValueOTOModel.metadata.label.name],
		// style: {
		// 	majorTickSize: 0,
		// 	axisLine: false
		// },
		renderer: 'onCategoryRender',
		label: {
			'text-anchor': 'start',
		},
		grid: false,
	}
	],

	series: [{
		type: 'bar',
		xField: SDBP.modelGen.budget.analysis.BudgetAnalysisChartValueOTOModel.metadata.label.name,
		yField: [SDBP.modelGen.budget.analysis.BudgetAnalysisChartValueOTOModel.metadata.targetValue.name, SDBP.modelGen.budget.analysis.BudgetAnalysisChartValueOTOModel.metadata.sourceValue.name],
		colors: ['#abaaa9', '#668b97'],
		highlight: false,
		stacked: false,
		style: {
			inGroupGapWidth: 0
		},
		axis: 'bottom',
		tooltip: {
			trackMouse: true,
			allowBlank: false,

			listeners: {
				beforeshow: function (toolTip/*, model, item*/) {
					return toolTip.html != null;
				}
			},
			renderer: 'onBarRender'
		}
	}]
});