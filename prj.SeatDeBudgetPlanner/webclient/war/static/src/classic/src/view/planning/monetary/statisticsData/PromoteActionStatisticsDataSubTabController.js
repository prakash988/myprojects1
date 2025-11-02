/**
 * PromoteActionStatisticsDataSubTab
 *
 * @author priyanka.khatawate
 * @since 13-08-2019
 */
Ext.define('SDBP.view.planning.monetary.statisticsData.PromoteActionStatisticsDataSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPromoteActionStatisticsDataSubTabController',

	requires: [
		'BC.utils.NumberUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'BC.utils.TaskUtils',
		'Ext.util.Format',
		'SDBP.i18n',
		'SDBP.EnumMetadata'
	],

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			secondaryGroupingType = vm.get('secondaryGroupingType'),
			params = {
				promoteActionVersionId: vm.get('promoteActionVersionId'),
				promoteActionCarBrand: vm.get('promoteActionCarBrand'),
				primaryGroupingType: vm.get('primaryGroupingType'),
				secondaryGroupingType: (secondaryGroupingType === null) ? null : BC.utils.RecordUtils.idOf(secondaryGroupingType),
				includeForecast: vm.get('forecastIncluded')
			},
			url = 'promoteAction/readPromoteActionStatisticsData.json';

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type {SDBP.planning.monetary.action.statistics.PromoteActionStatisticsDataOTO}
				 */
				var data = result.data;
				if (result.success && data) {
					vm.set('promoteActionVersionId', data.promoteActionVersionId);
					vm.set('dataSourceType', data.dataSourceType);
					vm.set('promoteActionCarBrand', data.promoteActionCarBrand);
					vm.set('primaryGroupingType', data.primaryGroupingType);
					vm.set('secondaryGroupingType', data.secondaryGroupingType);
					vm.set('includeForecast', data.forecastIncluded);
					vm.set('promoteActionCarBrandFilterModificationPermissionLevel', data.promoteActionCarBrandFilterModificationPermissionLevel);
					vm.set('externalActionDataUpdatingPermissionLevel', data.externalActionDataUpdatingPermissionLevel);
					vm.set('promoteActionStatisticsGenerationPermissionLevel', data.promoteActionStatisticsGenerationPermissionLevel);
					vm.getStore('treeStore').setRoot({ children: data.itemList, expanded: true });

					me.updateGridTooltips(data.dataSourceType);

				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	updateGridTooltips: function(dataSourceType) {
		var grid = this.lookupReference('treeGrid'),
			headerCt = grid.headerCt,
			cols = headerCt.getGridColumns();

		for (let i = 0; i < cols.length; i++) {
			let col = cols[i],
				tooltipText = null;
			if (col.dataIndex === SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsItemOTOModel.metadata.totalVolumeValue.name) {
				tooltipText = Ext.String.format(SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.TOTAL_VOLUME_VALUE, dataSourceType);
			} else if (col.dataIndex === SDBP.modelGen.planning.monetary.action.statistics.PromoteActionStatisticsItemOTOModel.metadata.plannedCarCount.name) {
				tooltipText = Ext.String.format(SDBP.i18n.text.planning.monetary.statistics.grid.field.tooltip.PLANNED_CAR_COUNT, dataSourceType);

			}
			if (tooltipText) {
				let el = col.titleEl,
					tooltipType = col.tooltipType === 'qtip' ? 'data-qtip' : 'title';

				el.dom.setAttribute(tooltipType, tooltipText);
				col.tooltip = tooltipText;
			}
		}
	},

	onCarBrandChange: function (combo, value) {
		var me = this,
			brandLogoContainer = this.lookupReference('brandLogo'),
			fieldsContainer = this.lookupReference('fieldsContainer');
		if (value === SDBP.EnumMetadata.planning.monetary.PromoteActionCarBrand.constants.CUPRA.name) {
			brandLogoContainer.addCls('cupra_blue');
			fieldsContainer.addCls('brand-color-blue')
		} else {
			brandLogoContainer.removeCls('cupra_blue');
			fieldsContainer.removeCls('brand-color-blue')
		}
		if (value === SDBP.EnumMetadata.planning.monetary.PromoteActionCarBrand.constants.SEAT.name) {
			brandLogoContainer.addCls('seat_orange');
			fieldsContainer.addCls('brand-color-orange')
		} else {
			brandLogoContainer.removeCls('seat_orange');
			fieldsContainer.removeCls('brand-color-orange')
		}
		if (value === SDBP.EnumMetadata.planning.monetary.PromoteActionCarBrand.constants.SEAT_CUPRA.name) {
			brandLogoContainer.addCls('seat_cupra_grey');
			fieldsContainer.addCls('brand-color-grey')
		} else {
			brandLogoContainer.removeCls('seat_cupra_grey');
			fieldsContainer.removeCls('brand-color-grey')
		}
		if (combo.hasFocus === true) {
			me.onRefresh();
		}
	},

	onPrimaryComboboxSelect: function (combo, newValue) {
		var vm = this.getViewModel();
		vm.set('secondaryGroupingType', null);
		if (vm && newValue) {
			if (combo.hasFocus === true) {
				this.onRefresh();
			}
		}
	},

	onSecondaryComboboxSelect: function (combo, newValue) {
		var vm = this.getViewModel();
		if (newValue === null) {
			vm.set('secondaryGroupingType', null);
		}
		if (combo.hasFocus === true) {
			this.onRefresh();
		}
	},

	onSecondaryComboFocus: function (combo) {
		combo.getStore().load();
		combo.getStore().on('load', function (store) {
			if (store.indexOf(this.getViewModel().get('primaryGroupingType')) >= 0) {
				store.removeAt(store.indexOf(this.getViewModel().get('primaryGroupingType')));
			}
		}, this)
	},

	promoteActionStatisticsDataReport: function () {
		var vm = this.getViewModel(),
			promoteActionVersionId = vm.get('promoteActionVersionId'),
			promoteActionCarBrand = vm.get('promoteActionCarBrand'),
			primaryGroupingType = vm.get('primaryGroupingType.id'),
			secondaryGroupingType = vm.get('secondaryGroupingType.id'),
			includeForecast = vm.get('forecastIncluded'),
			includeForecastWithPrognosis = vm.get('includeForecastWithPrognosis');

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'promoteAction/generateStatisticsDataReport.json',
					params: {
						promoteActionVersionId: promoteActionVersionId,
						promoteActionCarBrand: promoteActionCarBrand,
						primaryGroupingType: primaryGroupingType,
						secondaryGroupingType: secondaryGroupingType,
						includeForecast: includeForecast,
						includeForecastWithPrognosis: includeForecastWithPrognosis
					}
				}
			},
			true
		);
	},

	onUpdateData: function () {
		var me = this,
			v = me.getView();
		BC.utils.TaskUtils.runAsyncTaskProcess({
			statusInterval: 3000,
			refreshType: 'wait',
			processTitle: SDBP.i18n.text.common.text.TASK_RUNNING,
			requestConfig: {
				url: 'promoteAction/updateExternalData.json',
				params: {
					promoteActionId: v.lookupViewModel().get('promoteActionId')
				}
			},
			finishCallbackFn: function (result, success) {
				if (success) {
					me.onRefresh();
				}
			}
		});
	},

	onForecastChange: function (check, value) {
		var me = this,
			vm = this.getViewModel(),
			v = this.getView(),
			grid = this.lookupReference('treeGrid'),
			columns = v.resolveTreePanelColumns(value, vm.get('forecastWithPrognosisIncluded')),
			store = grid.getStore();

		grid.reconfigure(store, columns);
		vm.set('forecastIncluded', value);
		if (check.hasFocus === true) {
			me.onRefresh();
		}
	},

	onForecastWithPrognosisChange: function (check, value) {
		var vm = this.getViewModel(),
			v = this.getView(),
			grid = this.lookupReference('treeGrid'),
			columns = v.resolveTreePanelColumns(vm.get('forecastIncluded'), value),
			store = grid.getStore();

		vm.set('forecastWithPrognosisIncluded', value);
		grid.reconfigure(store, columns);
		this.updateGridTooltips(vm.get('dataSourceType'));
	},

	columnRenderer: function (value, metadata, record) {
		if (record.getData().itemLevel === 3) {
			metadata.tdCls = 'item-level-3-grey'
		} else if (record.getData().itemLevel === 2) {
			metadata.tdCls = 'item-level-2-grey'
		} else if (record.getData().itemLevel === 1) {
			metadata.tdCls = 'item-level-1-grey'
		} else if (record.getData().itemLevel === 0) {
			metadata.tdCls = 'item-level-0-grey'
		}
		return value;
	},

	plannedColumnRenderer: function (value, metadata, record) {
		if (record.getData().itemLevel === 3) {
			metadata.tdCls = 'item-level-3-blue'
		} else if (record.getData().itemLevel === 2) {
			metadata.tdCls = 'item-level-2-blue'
		} else if (record.getData().itemLevel === 1) {
			metadata.tdCls = 'item-level-1-blue'
		} else if (record.getData().itemLevel === 0) {
			metadata.tdCls = 'item-level-0-blue'
		}
		return value;
	},

	onColumnCellRender: function (value, metadata, record) {
		this.columnRenderer(value, metadata, record);
		return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER);
	},

	onPlannedColumnCellRender: function (value, metadata, record) {
		this.plannedColumnRenderer(value, metadata, record);
		return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER);
	},

	onDecimalColumnCellRender: function (value, metadata, record) {
		this.columnRenderer(value, metadata, record);
		return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL);
	},

	onDecimalPlannedColumnCellRender: function (value, metadata, record) {
		this.plannedColumnRenderer(value, metadata, record);
		return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL);
	},

	onCarCountColumnRender: function (value, metadata, record) {
		this.plannedColumnRenderer(value, metadata, record);
		if (value < 0) {
			return '<span class="deltaRowValues">' + value + '</span>';
		}
		return value;
	},

	onDeltaColumnCellRender: function (value, metadata, record) {
		var formattedValue = Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL);
		this.plannedColumnRenderer(value, metadata, record);
		if (value < 0) {
			return '<span class="deltaRowValues">' + formattedValue + '</span>';
		}
		return formattedValue;
	}
});