/**
 * Retail-Forecasting - Erfassung tab view model
 *
 * @author roman.klimes
 * @since 04.05.2020
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingErfassungTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmRetailForecastingErfassungTabViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
		'HDSM.model.retailforecasting.RetailForecastingErfassungModel',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel',
		'HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel'
	],

	stores: {
		gesamtStore: {
			type: 'tree',
			root: {
				visible: false
			},
			proxy: {
				type: 'memory'
			},
			model: 'HDSM.model.retailforecasting.RetailForecastingErfassungModel'
		},
		erfassungStore: {
			type: 'tree',
			root: {
				visible: false
			},
			proxy: {
				type: 'memory'
			},
			model: 'HDSM.model.retailforecasting.RetailForecastingErfassungModel'
		},
		yearStore: {
			type: 'bcPrimitiveValueStore',
			url: 'retailforecasting/readStichtagYears4Combo.json',
			tContext: '{tContext}'
		},
		monatStichtagStore: {
			type: 'bcKeyValueStore',
			url: 'retailforecasting/readStichtagForYear4Combo.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			proxy: {
				extraParams: {
					jahr: '{filterData.' + HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.year.name + '}'
				}
			}
		},
		districtStore: {
			type: 'bcKeyValueStore',
			url: 'retailforecasting/readDistrictForStichtag4Combo.json',
			tContext: '{tContext}',
			model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel',
			proxy: {
				extraParams: {
					stichtag: '{filterData.' + HDSM.modelGen.retailforecast.ForecastFilterDataOTOModel.metadata.idRFStichtag.name + '}'
				}
			}
		}
	},

	formulas: {
		gesamtContainerHeight: { // to hide horizontal scrollbar
			bind: '{gesamtHeight}',
			get: function (height) {
				const scrollbarHeight = 18;
				// We do not want horizontal scrollbar to be visible with the upper tree panel,
				// that's why it was nested into special container and its height is set to the
				// tree panel's height minus 18 (18 is height of scrollbar)
				// It means the horizontal scrollbar is always cut by diminished height of parent container
				return height - scrollbarHeight;
			}
		},


		abgabeRegionText: {
			bind: '{regionName}',
			get: function (regionName) {
				return 'Wollen Sie den Forecast wirklich für die gesamte Region ' + regionName + ' abgeben? Wenn Sie den Forecast abgeben, können Sie nachträglich keine Änderungen mehr vornehmen.';
			}
		},

		abgabeDistriktText: {
			bind: '{ditriktName}',
			get: function (ditriktName) {
				return 'Wollen Sie den Forecast wirklich für Distrikt ' + ditriktName + ' abgeben? Wenn Sie den Forecast abgeben, können Sie nachträglich keine Änderungen mehr vornehmen.';
			}
		},

		forecastAbgabeDLVBehavior: {
			bind: {
				forecastAbgabeDLVPermission: '{forecastAbgabeDLVPermission}',
				filterDataChanged: '{filterDataChanged}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.filterDataChanged) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastAbgabeDLVPermission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastAbgabeDLVPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				if (data.forecastAbgabeDLVPermission === BC.EnumMetadata.permissionLevel.constants.DISABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return { hidden: false, disabled: true };
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				return { hidden: true, disabled: false };
				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		forecastAbgabeRLBehavior: {
			bind: {
				forecastAbgabeRLPermission: '{forecastAbgabeRLPermission}',
				filterDataChanged: '{filterDataChanged}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.filterDataChanged) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastAbgabeRLPermission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastAbgabeRLPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				if (data.forecastAbgabeRLPermission === BC.EnumMetadata.permissionLevel.constants.DISABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		forecastZurueckDLVBehavior: {
			bind: {
				forecastZurueckDLVPermission: '{forecastZurueckDLVPermission}',
				filterDataChanged: '{filterDataChanged}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.filterDataChanged) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastZurueckDLVPermission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastZurueckDLVPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				if (data.forecastZurueckDLVPermission === BC.EnumMetadata.permissionLevel.constants.DISABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		forecastZurueckRLBehavior: {
			bind: {
				forecastZurueckRLPermission: '{forecastZurueckRLPermission}',
				filterDataChanged: '{filterDataChanged}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.filterDataChanged) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastZurueckRLPermission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastZurueckRLPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				if (data.forecastZurueckRLPermission === BC.EnumMetadata.permissionLevel.constants.DISABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		forecastAbschliessenBehavior: {
			bind: {
				forecastAbschliessenPermission: '{forecastAbschliessenPermission}',
				filterDataChanged: '{filterDataChanged}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.filterDataChanged) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastAbschliessenPermission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastAbschliessenPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				if (data.forecastAbschliessenPermission === BC.EnumMetadata.permissionLevel.constants.DISABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				return { hidden: true, disabled: false };
				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		forecastNewBehavior: {
			bind: {
				forecastNewPermission: '{forecastNewPermission}',
				filterDataChanged: '{filterDataChanged}',
				masterTabMode: '{masterTabMode}',
				forecastNeu: '{forecastNeu}'
			},
			get: function (data) {
				if (data.forecastNeu === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				if (data.filterDataChanged) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastNewPermission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastNewPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				if (data.forecastNewPermission === BC.EnumMetadata.permissionLevel.constants.DISABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		forecastBearbeitenBehavior: {
			bind: {
				forecastBearbeitenPermission: '{forecastBearbeitenPermission}',
				filterAnwendenDisabled: '{filterAnwendenDisabled}',
				filterDataChanged: '{filterDataChanged}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.filterDataChanged) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.forecastBearbeitenPermission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.filterAnwendenDisabled) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				if (data.forecastBearbeitenPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				if (data.forecastBearbeitenPermission === BC.EnumMetadata.permissionLevel.constants.DISABLED.name && data.masterTabMode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		forecastRefreshBehavior: {
			bind: {
				filterAnwendenDisabled: '{filterAnwendenDisabled}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.masterTabMode === BC.utils.BehaviorUtils.modes.edit) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (data.filterAnwendenDisabled) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.ENABLED;
			}
		},

		filterAnwendenBtnDisabled: {
			bind: {
				filterAnwendenDisabled: '{filterAnwendenDisabled}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				if (data.masterTabMode === BC.utils.BehaviorUtils.modes.edit) {
					return true;
				}
				return !!data.filterAnwendenDisabled;

			}
		},

		monatStichtagDisabled: {
			bind: {
				year: '{filterData.year}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				return data.masterTabMode === BC.utils.BehaviorUtils.modes.edit || !data.year;
			}
		},

		distriktDisabled: {
			bind: {
				idRFStichtag: '{filterData.idRFStichtag}',
				masterTabMode: '{masterTabMode}'
			},
			get: function (data) {
				return data.masterTabMode === BC.utils.BehaviorUtils.modes.edit || !data.idRFStichtag;
			}
		},

		buttonSaveDisabledBehavior: {
			bind: {
				bindTo: {
					rflimitItemList: '{rflimitItemList}',
					masterTabMode: '{masterTabMode}'
				},
				deep: true
			},
			get: function (data) {
				if (data.masterTabMode === BC.utils.BehaviorUtils.modes.edit) {
					for (let item in data.rflimitItemList) {
						if (data.rflimitItemList[item].wertList) {
							let sum = null;
							for (let i in data.rflimitItemList[item].wertList) {
								if (data.rflimitItemList[item].wertList[i].wert && !sum) {
									sum = data.rflimitItemList[item].diffHaendlerForecast ? data.rflimitItemList[item].diffHaendlerForecast : 0;
								}
								sum += data.rflimitItemList[item].wertList[i].wert;
							}
							if (sum && data.rflimitItemList[item].wert < sum) {
								return BC.utils.BehaviorUtils.behaviors.DISABLED;
							}
						}
					}
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		}
	},

	data: {
		filterData: undefined,
		rflimitItemList: null,
		status: undefined,
		modellSetList: [],
		gesamtModellSetColumnId: undefined,
		erfassungModellSetColumnId: undefined,
		gesamtHeight: undefined,
		regionName: null,
		ditriktName: null,
		masterTabMode: BC.utils.BehaviorUtils.modes.view,
		fcAbschliessen: {
			datumGeplant: null,
			timeGeplant: null,
		},
		filterAnwendenDisabled: true,
		filterDataChanged: true,
		forecastAbgabeDLVPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		forecastAbgabeRLPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		forecastZurueckDLVPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		forecastZurueckRLPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		forecastAbschliessenPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		forecastBearbeitenPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		forecastNewPermission: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		forecastNeu: null,
		refreshAfterNeuerForecast: true,
		expandedList: [],
		selectedRecordId: null
	}
});