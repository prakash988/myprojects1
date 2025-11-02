/**
 * PromoteActionStatisticsDataSubTab
 *
 * @author priyanka.khatawate
 * @since 13-08-2019
 */
Ext.define('SDBP.view.planning.monetary.statisticsData.PromoteActionStatisticsDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpPromoteActionStatisticsDataSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.LocalizedEnumCombo',
		'BC.utils.ClassicGridUtils',
		'BC.utils.CommonUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.NumberUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.tree.Column',
		'SDBP.EnumMetadata',
		'SDBP.component.planning.monetary.statistics.TreeGrid',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsDataOTOModel',
		'SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsItemOTOModel',
		'SDBP.view.planning.monetary.statisticsData.PromoteActionStatisticsDataSubTabController',
		'SDBP.view.planning.monetary.statisticsData.PromoteActionStatisticsDataSubTabViewModel'
	],


	viewModel: {
		type: 'sdbpPromoteActionStatisticsDataSubTabViewModel'
	},
	controller: 'sdbpPromoteActionStatisticsDataSubTabController',

	title: SDBP.i18n.text.PLAN_IST_VERGLEICH,

	listeners: {
		render: 'onRefresh'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'container',
			reference: 'fieldsContainer',
			width: '100%',
			height: 80,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'container',
					reference: 'brandLogo',
					width: 75,
					height: 80
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox'
					},
					margin: '0 0 0 15',
					items: [{
						xtype: 'bcLocalizedEnumCombo',
						margin: '10 0 0 15',
						forceSelection: true,
						fieldLabel: SDBP.i18n.text.MARKE,
						enumName: SDBP.EnumMetadata.planning.monetary.PromoteActionCarBrand.systemName,
						bind: {
							selection: '{promoteActionCarBrand}',
							behavior: '{carBrandBehavior}'
						},
						listeners: {
							change: 'onCarBrandChange'
						}
					}]
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox'
					},
					margin: '0 0 0 25',
					items: [
						{
							xtype: 'bcLocalizedEnumCombo',
							fieldLabel: SDBP.i18n.text.GRUPIERUNG_1,
							enumName: SDBP.EnumMetadata.planning.monetary.action.statistics.PromoteActionStatisticsGroupingType.systemName,
							metadata: SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsDataOTOModel.metadata.primaryGroupingType,
							forceSelection: true,
							margin: '10 0 10 0',
							emptyValue: true,
							editable: false,
							bind: {
								selection: '{primaryGroupingType}'
							},
							listeners: {
								change: 'onPrimaryComboboxSelect'
							}
						},
						{
							xtype: 'bcLocalizedEnumCombo',
							fieldLabel: SDBP.i18n.text.GRUPIERUNG_2,
							reference: 'groupingSecondCombo',
							enumName: SDBP.EnumMetadata.planning.monetary.action.statistics.PromoteActionStatisticsGroupingType.systemName,
							metadata: SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsDataOTOModel.metadata.secondaryGroupingType,
							forceSelection: true,
							addEmptyValue: true,
							editable: false,
							bind: {
								selection: '{secondaryGroupingType}'
							},
							listeners: {
								change: 'onSecondaryComboboxSelect',
								focus: 'onSecondaryComboFocus'
							}
						}
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox'
					},
					margin: '0 0 0 30',
					items: [
						{
							xtype: 'bcCheckBox',
							margin: '10 0 0 0',
							boxLabel: SDBP.i18n.text.VORLAUF_IST_ANZEIGEN,
							metadata: SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsDataOTOModel.metadata.forecastIncluded,
							bind: {
								value: '{includeForecast}'
							},
							listeners: {
								change: 'onForecastChange'
							}
						},
						{
							xtype: 'bcCheckBox',
							margin: '10 0 0 0',
							boxLabel: SDBP.i18n.text.view.planning.monetary.statisticsData.PromoteActionStatisticsDataSubTab.checkbox.FORECASTWITHPROGNOSIS,
							bind: {
								value: '{includeForecastWithPrognosis}'
							},
							listeners: {
								change: 'onForecastWithPrognosisChange'
							}
						}
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					margin: '0 0 0 60',
					items: [
						BC.component.Button.createButtonExport({
							text: SDBP.i18n.text.EXPORT_EXCEL,
							textAlign: 'left',
							formLine: true,
							margin: '10 0 10 0',
							handler: 'promoteActionStatisticsDataReport',
							bind: {
								behavior: '{promoteActionStatisticsGenerationBehavior}'
							}
						}),
						{
							xtype: 'button',
							iconCls: 'btn-icon-sync',
							text: SDBP.i18n.text.NEU_BERECHNEN,
							textAlign: 'left',
							formLine: true,
							handler: 'onUpdateData',
							bind: {
								behavior: '{externalDataUpdateBehavior}'
							}
						}
					]
				}
			]
		},
		{
			xtype: 'sdbpTreeGrid',
			reference: 'treeGrid',
			flex: 1,
			cls: 'noTreeIcon',
			useArrows: true,
			rowLines: true,
			enableColumnMove: false,
			enableColumnHide: false,
			enableColumnResize: false,
			bind: {
				store: '{treeStore}'
			},
			columns: function () {
				var v = this.up('sdbpPromoteActionStatisticsDataSubTab'),
					vm = v.getViewModel();
				return v.resolveTreePanelColumns(vm.get('forecastIncluded'));
			}


		}
	],

	resolveTreePanelColumns(isForecast, isForecastWithPrognosis) {
		var statisticsDataItemOTO = SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsItemOTOModel.metadata,
			defaultColumnWidth = 100,
			amountWidth = 130,
			getCol = function (config) {
				config.sortable = false;
				config.style = 'text-align: center;';
				config.width = config.width || defaultColumnWidth;
				config.cellTooltip = true;

				if (config.metadata.dataType === BC.utils.ComponentConstants.dataTypes.Integer) {
					config.cellTooltipRenderer = BC.utils.CommonUtils.CellTooltipNumberRenderer(BC.utils.NumberUtils.formats.INTEGER)
				}

				return BC.utils.ClassicGridUtils.getColumnByType(config);
			},
			columns = [{
				xtype: 'treecolumn',
				sortable: false,
				locked: true,
				width: 230,
				style: 'border-right:none;',
				dataIndex: statisticsDataItemOTO.itemName.name,
				cellTooltip: true,
				renderer: 'columnRenderer'

			}];

		columns.push({
			text: SDBP.i18n.text.planning.monetary.statistics.grid.title.PLANUNGSPARAMETER,
			style: {
				'text-align': 'center'
			},
			// columns: [{
			columns: [
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.TOTAL_VOLUME_VALUE,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.TOTAL_VOLUME_VALUE,
					metadata: statisticsDataItemOTO.totalVolumeValue,
					renderer: 'onColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.PLANNED_CAR_COUNT,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.PLANNED_CAR_COUNT,
					metadata: statisticsDataItemOTO.plannedCarCount,
					renderer: 'onColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.TOTAL_VOLUME_VALUE_RATE,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.TOTAL_VOLUME_VALUE_RATE,
					metadata: statisticsDataItemOTO.totalVolumeValueRate,
					renderer: 'onDecimalColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.ACTUAL_VOLUME_VALUE_RATE,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.ACTUAL_VOLUME_VALUE_RATE,
					metadata: statisticsDataItemOTO.actualVolumeValueRate,
					renderer: 'onDecimalColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.PLANNED_UPE,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.PLANNED_UPE,
					metadata: statisticsDataItemOTO.plannedUpe,
					width: amountWidth,
					renderer: 'onDecimalColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.ACTUAL_UPE,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.ACTUAL_UPE,
					metadata: statisticsDataItemOTO.actualUpe,
					width: amountWidth,
					renderer: 'onDecimalColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.PLANNED_AMOUNT_PER_CAR,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.PLANNED_AMOUNT_PER_CAR,
					metadata: statisticsDataItemOTO.plannedAmountPerCar,
					renderer: 'onDecimalColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.ACTUAL_AMOUNT_PER_CAR,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.ACTUAL_AMOUNT_PER_CAR,
					metadata: statisticsDataItemOTO.actualAmountPerCar,
					renderer: 'onDecimalColumnCellRender'
				})
			]
			// }]
		});

		if (isForecast) {
			columns.push({
				text: SDBP.i18n.text.VERKAUFSFORDERUNG_ANTRAGE__IST,
				style: {
					'text-align': 'center'
				},
				// columns: [{
				columns: [
					getCol({
						text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.CAR_COUNT,
						metadata: statisticsDataItemOTO.actualCarCount,
						renderer: 'onColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.EURO,
						metadata: statisticsDataItemOTO.actualAmount,
						tooltip: SDBP.i18n.text.plan.statistic.euro.TOOLTIP,
						width: amountWidth,
						renderer: 'onDecimalColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.OE,
						metadata: statisticsDataItemOTO.actualAmountPerCar,
						renderer: 'onDecimalColumnCellRender'
					})
				]
				// }]
			});

			columns.push({
				//text: Ext.String.format(SDBP.i18n.text.VORLAUF_NACH_AKTIONS_KENNZEICHEN_NADIN_, dataSourceType),
				style: {
					'text-align': 'center'
				},
				bind: {
					text: '{forecastColumnText}'
				},
				// columns: [{
				columns: [
					getCol({
						text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.CAR_COUNT,
						metadata: statisticsDataItemOTO.forecastCarCount,
						renderer: 'onColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.EURO,
						metadata: statisticsDataItemOTO.forecastAmount,
						tooltip: SDBP.i18n.text.plan.statistic.euro.TOOLTIP,
						width: amountWidth,
						renderer: 'onDecimalColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.OE,
						metadata: statisticsDataItemOTO.forecastAmountPerCar,
						renderer: 'onDecimalColumnCellRender'
					})
				]
				// }]

			});
			// columns.push({
			// 	text: SDBP.i18n.text.VERKAUFSFORDERUNG_GESAMT__IST,
			// 	style: {
			// 		'text-align': 'center'
			// 	},
			// 	columns: [{
			// 		columns: [
			// 			getCol({
			// 				text: SDBP.i18n.text.ANZAL,
			// 				metadata: statisticsDataItemOTO.totalCarCount,
			// 				renderer: 'onColumnCellRender'
			// 			}),
			// 			getCol({
			// 				text: SDBP.i18n.text.EURO,
			// 				metadata: statisticsDataItemOTO.totalAmount,
			// 				tooltip: SDBP.i18n.text.plan.statistic.euro.TOOLTIP,
			// 				renderer: 'onDecimalColumnCellRender'
			// 			}),
			// 			getCol({
			// 				text: SDBP.i18n.text.OE,
			// 				metadata: statisticsDataItemOTO.totalAmountPerCar,
			// 				renderer: 'onDecimalColumnCellRender'
			// 			})
			// 		]
			// 	}]
			// });
		} else {
			columns.push({
				text: SDBP.i18n.text.VERKAUFSFORDERUNG_ANTRAGE__IST,
				style: {
					'text-align': 'center'
				},
				// columns: [{
				// 	text: SDBP.i18n.text.TOTAL,
				// 	style: {
				// 		'text-align': 'center'
				// 	},
				columns: [
					getCol({
						text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.CAR_COUNT,
						metadata: statisticsDataItemOTO.actualCarCount,
						renderer: 'onColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.EURO,
						metadata: statisticsDataItemOTO.actualAmount,
						tooltip: SDBP.i18n.text.plan.statistic.euro.TOOLTIP,
						width: amountWidth,
						renderer: 'onDecimalColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.OE,
						metadata: statisticsDataItemOTO.actualAmountPerCar,
						renderer: 'onDecimalColumnCellRender'
					})
				]
				// }]
			});

		}

		columns.push({
			text: SDBP.i18n.text.planning.monetary.statistics.grid.title.FORECAST_WITHOUT_PROGNOSIS,
			style: {
				'text-align': 'center'
			},
			// columns: [{
			// 	style: {
			// 		'text-align': 'center'
			// 	},
			columns: [
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.FORECAST_WITHOUT_PROGNOSIS_CAR_COUNT,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.FORECAST_WITHOUT_PROGNOSIS_CAR_COUNT,
					metadata: statisticsDataItemOTO.forecastWithoutPrognosisCarCount,
					renderer: 'onPlannedColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.FORECAST_WITHOUT_PROGNOSIS_PLANNED_CAR_COUNT,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.FORECAST_WITHOUT_PROGNOSIS_PLANNED_CAR_COUNT,
					metadata: statisticsDataItemOTO.forecastWithoutPrognosisPlannedCarCount,
					renderer: 'onPlannedColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.PLANNED_BUDGET,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.PLANNED_BUDGET,
					metadata: statisticsDataItemOTO.forecastWithoutPrognosisPlannedBudget,
					width: amountWidth,
					renderer: 'onDecimalPlannedColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.FORECAST_AMOUNT,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.FORECAST_AMOUNT,
					metadata: statisticsDataItemOTO.forecastWithoutPrognosisForecastAmount,
					width: amountWidth,
					renderer: 'onDecimalPlannedColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.ACTUAL_AMOUNT,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.ACTUAL_AMOUNT,
					metadata: statisticsDataItemOTO.forecastWithoutPrognosisActualAmount,
					width: amountWidth,
					renderer: 'onDecimalPlannedColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.DELTA_FORECAST_AMOUNT,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.DELTA_FORECAST_AMOUNT,
					metadata: statisticsDataItemOTO.forecastWithoutPrognosisDeltaForecastAmount,
					width: amountWidth,
					renderer: 'onDeltaColumnCellRender'
				}),
				getCol({
					text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.DELTA_ACTUAL_AMOUNT,
					tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.DELTA_ACTUAL_AMOUNT,
					metadata: statisticsDataItemOTO.forecastWithoutPrognosisDeltaActualAmount,
					width: amountWidth,
					renderer: 'onDeltaColumnCellRender'
				})
			]
			// }]
		});

		if (isForecastWithPrognosis) {
			columns.push({
				text: SDBP.i18n.text.planning.monetary.statistics.grid.title.FORECAST_WITH_PROGNOSIS,
				style: {
					'text-align': 'center'
				},
				// columns: [{
				// 	style: {
				// 		'text-align': 'center'
				// 	},
				columns: [
					getCol({
						text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.FORECAST_WITH_PROGNOSIS_CAR_COUNT,
						tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.FORECAST_WITH_PROGNOSIS_CAR_COUNT,
						metadata: statisticsDataItemOTO.forecastWithPrognosisCarCount,
						renderer: 'onPlannedColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.FORECAST_WITH_PROGNOSIS_PLANNED_CAR_COUNT,
						tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.FORECAST_WITH_PROGNOSIS_PLANNED_CAR_COUNT,
						metadata: statisticsDataItemOTO.forecastWithPrognosisPlannedCarCount,
						renderer: 'onDecimalPlannedColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.FORECAST_WITH_PROGNOSIS_ACTUAL_CAR_COUNT,
						tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.FORECAST_WITH_PROGNOSIS_ACTUAL_CAR_COUNT,
						metadata: statisticsDataItemOTO.forecastWithPrognosisActualCarCount,
						renderer: 'onDecimalPlannedColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.PLANNED_BUDGET,
						tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.PLANNED_BUDGET,
						metadata: statisticsDataItemOTO.forecastWithPrognosisPlannedBudget,
						width: amountWidth,
						renderer: 'onDecimalPlannedColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.FORECAST_AMOUNT,
						tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.FORECAST_AMOUNT,
						metadata: statisticsDataItemOTO.forecastWithPrognosisForecastAmount,
						width: amountWidth,
						renderer: 'onDecimalPlannedColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.ACTUAL_AMOUNT,
						tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.ACTUAL_AMOUNT,
						metadata: statisticsDataItemOTO.forecastWithPrognosisActualAmount,
						width: amountWidth,
						renderer: 'onDecimalPlannedColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.DELTA_FORECAST_AMOUNT,
						tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.DELTA_FORECAST_AMOUNT,
						metadata: statisticsDataItemOTO.forecastWithPrognosisDeltaForecastAmount,
						width: amountWidth,
						renderer: 'onDeltaColumnCellRender'
					}),
					getCol({
						text: SDBP.i18n.text.planning.monetary.statistics.grid.field.label.DELTA_ACTUAL_AMOUNT,
						tooltip: SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.DELTA_ACTUAL_AMOUNT,
						metadata: statisticsDataItemOTO.forecastWithPrognosisDeltaActualAmount,
						width: amountWidth,
						renderer: 'onDeltaColumnCellRender'
					})
				]
				// }]
			});
		}

		// columns.push({
		// 	text: SDBP.i18n.text.PLANNUNG,
		// 	style: {
		// 		'text-align': 'center'
		// 	},
		// 	columns: [{
		// 		text: SDBP.i18n.text.TOTAL,
		// 		style: {
		// 			'text-align': 'center'
		// 		},
		// 		columns: [
		// 			getCol({
		// 				text: SDBP.i18n.text.ANZAL,
		// 				metadata: statisticsDataItemOTO.plannedCarCount,
		// 				renderer: 'onPlannedColumnCellRender'
		// 			}),
		// 			getCol({
		// 				text: SDBP.i18n.text.EURO,
		// 				metadata: statisticsDataItemOTO.plannedAmount,
		// 				renderer: 'onDecimalPlannedColumnCellRender'
		// 			}),
		// 			getCol({
		// 				text: SDBP.i18n.text.OE,
		// 				metadata: statisticsDataItemOTO.plannedAmountPerCar,
		// 				renderer: 'onDecimalPlannedColumnCellRender'
		// 			})
		// 		]
		// 	},
		// 		{
		// 			text: SDBP.i18n.text.DELTA,
		// 			style: {
		// 				'text-align': 'center'
		// 			},
		//
		// 			columns: [
		// 				getCol({
		// 					text: SDBP.i18n.text.ANZAL,
		// 					metadata: statisticsDataItemOTO.deltaCarCount,
		// 					renderer: 'onCarCountColumnRenderer'
		// 				}),
		// 				getCol({
		// 					text: SDBP.i18n.text.EURO,
		// 					metadata: statisticsDataItemOTO.deltaAmount,
		// 					renderer: 'onDeltaColumnCellRender'
		// 				}),
		// 				getCol({
		// 					text: SDBP.i18n.text.OE,
		// 					metadata: statisticsDataItemOTO.deltaAmountPerCar,
		// 					renderer: 'onDeltaColumnCellRender'
		// 				})
		// 			]
		// 		}
		// 	]
		// });
		return columns;
	}
});