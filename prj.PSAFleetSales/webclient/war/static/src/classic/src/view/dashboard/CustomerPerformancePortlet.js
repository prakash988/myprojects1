/**
 * CustomerPerformancePortlet
 *
 * @author Sreeraj Rajappan
 * @since 22-03-2018
 */
Ext.define('PSAFS.view.dashboard.CustomerPerformancePortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.psafsCustomerPerformancePortlet',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'Ext.chart.interactions.ItemHighlight', //Required here for cartesian chart
		'Ext.chart.series.Cartesian',
		'Ext.form.field.Display',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Toolbar',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel',
		'PSAFS.view.dashboard.CustomerPerformancePortletController',
		'PSAFS.view.dashboard.CustomerPerformancePortletViewModel'
	],

	uses: [
		'Ext.chart.axis.Category',
		'Ext.chart.axis.Numeric',
		'Ext.chart.series.Bar',
		'Ext.toolbar.Fill',
		'PSAFS.view.customer.performance.CustomerPerformanceBrowseTab'
	],

	viewTemplate: {
		viewModel: {
			type: 'psafsCustomerPerformancePortletViewModel'
		},
		controller: 'psafsCustomerPerformancePortletController',

		listeners: {
			refresh: 'onRefresh'
		},

		getCustomerPerformanceTabConfig: function () {
			return { xtype: 'psafsCustomerPerformanceBrowseTab' };
		},

		collapsible: false,

		width: 850,
		minWidth: 850, //required here
		height: 320,
		bodyStyle: 'border: none;',

		title: PSAFS.i18n.text.customer.dashboard.title.CUSTOMER_PERFORMANCE,

		layout: {
			type: 'hbox',
			align: 'center'
		},

		items: [
			{
				xtype: 'cartesian',
				width: 500,
				height: 250,
				bodyStyle: 'border: none',
				cls: 'barChartSmall',
				legend: {
					position: 'bottom',
					labelFont: 'normal 11px Arial, Helvetica, Sans-Serif !important'
				},
				bind: {
					store: '{chartValueStore}',
					colors: '{colors}'
				},

				axes: [{
					type: 'numeric',
					position: 'left',
					fields: [
						PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.target.name,
						PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.actual.name
					],
					minimum: 0
				}, {
					type: 'category',
					position: 'bottom',
					fields: [PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.label.name]
				}],

				series: [{
					type: 'bar',
					title: [
						PSAFS.i18n.text.customer.dashboard.tooltip.TARGET,
						PSAFS.i18n.text.customer.dashboard.tooltip.ACTUAL
					],
					xField: PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.label.name,
					yField: [
						PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.target.name,
						PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.actual.name
					],
					stacked: false,
					style: {
						opacity: 0.80,
						minBarWidth: 6,
						maxBarWidth: 6
					},
					highlightCfg: {
						strokeStyle: 'blue',
						fillStyle: '#a61120'
					},
					tooltip: {
						trackMouse: true,  // required for ExtJs 6.2 otherwise the tooltip won't be displayed
						renderer: 'onBarTipRender'
					}
				}]
			},
			{
				xtype: 'container',
				margin: '0 0 0 0',
				layout: {
					type: 'vbox',
					align: 'top'
				},
				items: [
					{
						layout: {
							type: 'hbox',
							align: 'top'
						},
						height: 200,
						items: [
							{
								xtype: 'cartesian',
								width: 150,
								height: 182,
								bodyStyle: 'border: none; top:0;',
								bind: {
									store: '{quarterChartValueStore}',
									colors: '{colors}'
								},
								cls: 'barChartSmall',
								axes: [{
									type: 'numeric',
									position: 'left',
									fields: [
										PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.target.name,
										PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.actual.name
									],
									minimum: 0
								}, {
									type: 'category',
									position: 'bottom',
									fields: [PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.label.name]
								}],

								series: [{
									type: 'bar',
									title: [
										PSAFS.i18n.text.customer.dashboard.tooltip.TARGET,
										PSAFS.i18n.text.customer.dashboard.tooltip.ACTUAL
									],
									xField: PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.label.name,
									yField: [
										PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.target.name,
										PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.actual.name
									],
									stacked: false,
									style: {
										opacity: 0.80,
										minBarWidth: 15,
										maxBarWidth: 15
									},
									highlightCfg: {
										strokeStyle: 'blue',
										fillStyle: '#a61120'
									},
									tooltip: {
										trackMouse: true,  // required for ExtJs 6.2 otherwise the tooltip won't be displayed
										renderer: 'onBarTipRender'
									}
								}]
							},
							{
								xtype: 'cartesian',
								width: 150,
								height: 182,
								bodyStyle: 'border: none; top:0;',
								bind: {
									store: '{yearChartValueStore}',
									colors: '{colors}'
								},
								cls: 'barChartSmall',
								axes: [{
									type: 'numeric',
									position: 'left',
									fields: [
										PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.target.name,
										PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.actual.name
									],
									minimum: 0
								}, {
									type: 'category',
									position: 'bottom',
									fields: [PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.label.name]
								}],

								series: [{
									type: 'bar',
									title: [
										PSAFS.i18n.text.customer.dashboard.tooltip.TARGET,
										PSAFS.i18n.text.customer.dashboard.tooltip.ACTUAL
									],
									xField: PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.label.name,
									yField: [
										PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.target.name,
										PSAFS.modelGen.customer.performance.CustomerPerformanceChartValueOTOModel.metadata.actual.name
									],
									stacked: false,
									style: {
										opacity: 0.80,
										minBarWidth: 15,
										maxBarWidth: 15
									},
									highlightCfg: {
										strokeStyle: 'blue',
										fillStyle: '#a61120'
									},
									tooltip: {
										trackMouse: true,  // required for ExtJs 6.2 otherwise the tooltip won't be displayed
										renderer: 'onBarTipRender'
									}
								}]
							}
						]
					},
					{
						xtype: 'displayfield',
						style: 'text-align: center;padding-left: 15px;',
						value: PSAFS.i18n.text.$customer.dashboard.link.CUSTOMER_PERFORMANCE,
						renderer: 'linkRenderer'
					}
				]
			}
		],

		dockedItems: [{
			xtype: 'toolbar',
			dock: 'top',
			style: 'background: transparent; border: none; padding-right:3px !important;',

			items: [
				{
					xtype: 'bcLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.customer.performance.CustomerPerformanceOverviewType.systemName,
					width: 175,
					forceSelection: true,
					allowBlank: false,
					bind: {
						selection: '{customerPerformanceOverviewData.customerPerformanceOverviewType}'
					},
					listeners: {
						change: 'onOverviewTypeChange'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					editable: true,
					hideTrigger: true,
					hidden: true,
					allowBlank: false,
					minChars: 1,
					labelStyle: 'text-align: left; padding-top: 2px !important;',
					queryParam: 'query',
					bind: {
						store: '{usersOverviewStore}',
						hidden: '{usersOverviewComboHidden}',
						selection: '{customerPerformanceOverviewData.selectedSalesAreaResponsibleKamUser}'
					},
					listeners: {
						select: 'onComboSelect'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					editable: true,
					hideTrigger: true,
					hidden: true,
					allowBlank: false,
					minChars: 3,
					defaultBindProperty: 'selection',
					labelStyle: 'text-align: left; padding-top: 2px !important;',
					queryParam: 'query',
					bind: {
						store: '{customersOverviewStore}',
						hidden: '{customersOverviewComboHidden}',
						selection: '{customerPerformanceOverviewData.selectedCustomer}'
					},
					listeners: {
						select: 'onComboSelect'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					editable: true,
					defaultBindProperty: 'selection',
					hidden: true,
					allowBlank: false,
					minChars: 3,
					labelStyle: 'text-align: left; padding-top: 2px !important;',
					queryParam: 'query',
					bind: {
						store: '{customerContractStore}',
						hidden: '{customerContractComboHidden}',
						selection: '{customerPerformanceOverviewData.selectedCustomerContractType}'
					},
					listeners: {
						change: 'onComboChange'
					}
				},
				'->',
				{
					xtype: 'bcLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.customer.performance.CustomerPerformanceCustomerType.systemName,
					width: 175,
					forceSelection: true,
					allowBlank: false,
					bind: {
						selection: '{customerPerformanceOverviewData.customerPerformanceCustomerType}'
					},
					listeners: {
						change: 'onComboChange'
					}
				},
				{
					xtype: 'bcLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.customer.performance.CustomerPerformaceRelevantDataType.systemName,
					width: 150,
					forceSelection: true,
					allowBlank: false,
					bind: {
						selection: '{customerPerformanceOverviewData.customerPerformanceRelevantDataType}'
					},
					listeners: {
						change: 'onComboChange'
					}
				}
			]
		}]
	}
});
