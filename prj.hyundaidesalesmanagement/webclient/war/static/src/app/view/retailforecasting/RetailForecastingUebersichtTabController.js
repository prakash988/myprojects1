/**
 * Retail-Forecasting - Übersicht tab controller
 *
 * @author roman.klimes
 * @since 11.11.2020
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingUebersichtTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmRetailForecastingUebersichtTabController',

	requires: [
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'HDSM.EnumMetadata',
		'HDSM.i18n',
		'HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel',
		'HDSM.modelGen.retailforecast.ForecastItemOTOModel',
		'HDSM.modelGen.retailforecast.ForecastUebersichtParamsITOModel'
	],

	init: function () {
		const me = this,
			vm = me.getViewModel();

		vm.bind('{filterData}', function (filterData) {
			vm.getStore('uebersichtStore').setRoot({ visible: false });

			if (filterData.year && filterData.idRFStichtag) {
				vm.set('filterAnwendenDisabled', false);
			} else {
				vm.set('filterAnwendenDisabled', true);
			}
		}, this, { deep: true });

		vm.bind({
			bindTo: '{filterData}',
			single: true
		}, function (filterData) {
			if (filterData.year && filterData.idRFStichtag) {
				me.onRefresh();
			}
		});
	},

	setPreselected: function(filterData) {
		const filters = this.getView().config.preselectedFilters;

		if (filters) {
			if (filters.idRFStichtag) {
				filterData[HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.idRFStichtag.name] = filters.idRFStichtag;
				filterData[HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.year.name] = filters.year;
			};

			if (filters.idDistrikt) {
				filterData[HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.idDistrikt.name] = filters.idDistrikt;
			};
		}
		return filterData;
	},

	onRender: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel();

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'retailforecasting/readUbersichtFilterData.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type HDSM.retailforecast.ForecastFilterDataOTO */
				const data = result.data;

				if (result.success && data) {

					const combinedData = me.setPreselected(data);
					vm.set('filterData', combinedData);
				}
				view.setLoading(false);
			})
			.done();
	},

	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			metadata = HDSM.modelGen.retailforecast.ForecastItemOTOModel.metadata,
			nodeTypes = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants,
			MODELL_SET_COLUMN_INDEX = 1, // next to Ziele

			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			filterData = vm.get('filterData'),

			/** @type HDSM.retailforecast.ForecastUebersichtParamsITO */
			params = BC.utils.RecordUtils.getByTOMetadata(filterData, HDSM.modelGen.retailforecast.ForecastUebersichtParamsITOModel.metadata);

		if (!view.down('bcFormPanel').isValid()) {
			// if filter form is not valid, do not request graph data
			return;
		}

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'retailforecasting/readForecastUbersicht.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type HDSM.retailforecast.ForecastOTO */
				const data = result.data;

				if (result.success && data && data.modellSetList) {
					let treePanel = view.down('hdsmTreePanel'),
						headerContainer = treePanel.normalGrid.getHeaderContainer(),
						defineParentTotal = (child) => {
							// sets parentTotal on Kanäle nodes as their dealer's total (it is used for automatic recalculation of Anteil Kanäle column)
							if (child.get(metadata.forecastWertNodeTyp.name) === nodeTypes.VERTRIEB_KANAL.name) {
								child.set('parentTotal', child.parentNode.get(metadata.total.name));
							}
							child.eachChild(defineParentTotal);
						};

					if (JSON.stringify(vm.get('modellSetList')) !== JSON.stringify(data.modellSetList)) {
						// in case modelSetList has changed, we have to reconfigure it
						vm.set('modellSetList', data.modellSetList);
						headerContainer.remove(headerContainer.queryById(vm.get('modellSetColumnId')));
						vm.set('modellSetColumnId', headerContainer.insert(MODELL_SET_COLUMN_INDEX, me.createModellSetsColumn(data.modellSetList)).getId());
						treePanel.reconfigure();
						treePanel.getView().refresh();
					}

					me.flattenModellSetWertValues(data.data);

					vm.getStore('uebersichtStore').setRoot({ children: data.data, expanded: true });
					vm.getStore('uebersichtStore').setRootVisible(false);
					vm.getStore('uebersichtStore').getRoot().eachChild(defineParentTotal);
				}
				view.setLoading(false);
			})
			.done();
	},

	/**
	 * @param {HDSM.retailforecast.ForecastModellSetOTO[]} modellSetList
	 * @returns {Ext.Component|Object|Ext.Component[]|Object[]} modellSetColumns
	 */
	createModellSetsColumn: function (modellSetList) {
		const getCol = function (config) {
			config.sortable = false;
			config.style = 'text-align: center; background:#f6f3f2; white-space:normal;';
			config.align = 'center';
			config.cls = 'hdsm-forecastingColumn hdsm-dynamicColumn';
			config.width = config.width || 50;
			return BC.utils.ClassicGridUtils.getColumnByType(config);
		};

		let modellSetColumns = [];

		for (let i = 0; i < modellSetList.length; i++) {
			modellSetColumns.push(
				getCol({
					text: modellSetList[i].modellSetName,
					metadata: {
						name: modellSetList[i].idModellSet,
						dataType: 'Integer'
					},
					renderer: 'onModellSetRender'
				})
			)
		}

		return {
			text: HDSM.i18n.text.MODELLSET,
			columns: modellSetColumns
		}
	},

	/**
	 * @param {HDSM.retailforecast.ForecastItemOTO[]} data
	 */
	flattenModellSetWertValues: function (data) {
		for (let i = 0; i < data.length; i++) {
			if (data[i].modellSetWertValues) {
				for (let item in data[i].modellSetWertValues) {
					if (!Ext.isEmpty(item)) {
						data[i][item] = data[i].modellSetWertValues[item];
					}
				}
				delete data[i].modellSetWertValues;
			}
			if (data[i].children) {
				this.flattenModellSetWertValues(data[i].children);
			}
		}
	},

	/**
	 * @param {HDSM.retailforecast.ForecastModellSetWertOTO} value
	 * @param {Object} metadata
	 * @param {Ext.data.Model} record
	 * @returns {Number}
	 */
	onModellSetRender: function (value, metadata, record) {
		const nodeTypes = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants,
			/** @type HDSM.retailforecast.ForecastItemOTO */
			data = record.getData();

		if (value && data.forecastWertNodeTyp !== nodeTypes.VERTRIEB_KANAL.name) {
			metadata.tdAttr = `data-qtip="Aktuell ${value.retailIst} Retails (IST)"`;
			if (value.retailIst > value.wert) {
				metadata.tdCls = 'forecasting-red-cell';
			}
		}
		return value && value.wert;
	},

	onIconColumnRender: function (value, metaData, record) {
		const data = record.getData();
		let color = 'grey';
		switch (data.forecastWertNodeTyp) {
			case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name:
			case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.HAENDLER.name:
				return '';
			default:
				if (record.firstChild) {
					if (record.firstChild.data.forecastWertNodeTyp !== HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name) {
						return '';
					}
					if (record.firstChild.data.visible) {
						color = 'green';
					}
					return '<span class="fa-stack" style="color:' + color + ';font-size:8px"><span class="fa fa-circle-o fa-stack-2x"><strong class="fa-stack-1x" style="font-size:11px;padding-top:3px">K</strong></span></span>';
				} else {
					return '';
				}
		}
	},

	treeColumnRender: function (value, metadata, record) {
		let data = record.data;
		metadata.tdAttr = `data-qtip=""`;
		if (data.forecastWertNodeTyp === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name && data.tooltip) {
			metadata.tdAttr = `data-qtip="` + data.tooltip + `"`;
		}
		return value;
	},

	/**
	 *
	 * @param {HDSM.component.tree.TreePanel} treeView
	 * @param tdElement
	 * @param {number} rowIndex
	 * @param {number} colIndex
	 * @param {Event} event
	 * @param {HDSM.modelGen.retailforecast.ForecastItemOTOModel} record
	 */
	onIconColumnClick: function (treeView, tdElement, rowIndex, colIndex, event, record) {
		const me = this,
			view = me.getView(),
			forecastWertNodeTyp = record.get(HDSM.modelGen.retailforecast.ForecastItemOTOModel.metadata.forecastWertNodeTyp.name);

		let spanWithColor = tdElement.getElementsByClassName('fa-stack'),
			childVisible = true;

		if (forecastWertNodeTyp !== HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name && forecastWertNodeTyp !== HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.HAENDLER.name &&
			record.firstChild && record.firstChild.data.forecastWertNodeTyp === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name) {

			view.setLoading(true);

			setTimeout(function () {
				Ext.suspendLayouts();
				record.eachChild((child) => {
					if (child.data.forecastWertNodeTyp === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name) {
						if (child.data.visible) {
							child.set('visible', false);
							childVisible = false;
						} else {
							child.set('visible', true);
						}
					}
				});

				if (childVisible) {
					spanWithColor[0].style.color = 'green';
				} else {
					spanWithColor[0].style.color = 'grey';
				}

				Ext.resumeLayouts(true);
				view.setLoading(false);
			}, 50);
		}
	},

	onExportClick: function () {
		let me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			filterData = vm.get('filterData'),
			params = {
				stichTagId: filterData.idRFStichtag
			};

		const requestConfig = {};
		BC.utils.ResourceUtils.generateAndDownloadDocument({
			renderTo: view.getEl(),
			tContext: vm.get('tContext'),
			requestConfig:
				Ext.Object.merge({
					url: `retailforecasting/readUebersichtReport.json`,
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					method: 'GET'
				}, requestConfig)
		}, true);
	},

	onYearChange: function (component) {
		if (component.hasFocus) {
			this.getViewModel().set('filterData.idRFStichtag', null);
		}
	}
});