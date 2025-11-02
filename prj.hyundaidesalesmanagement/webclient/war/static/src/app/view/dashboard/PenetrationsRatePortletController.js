// Ext.define('HDSM.modelGen.penetrationsRate.PenetrationsRatePortletDataItemWithNameOTOModel', {
// 	extend: 'HDSM.modelGen.penetrationsRate.PenetrationsRatePortletDataOTOModel',
// 	//requires: [ 'BC.utils.RecordUtils' ],
//
// 	/**
// 	 * @typedef {Object} HDSM.penetrationsRate.PenetrationsRatePortletDataItemOTO
// 	 * @property {BC.LocalizedEnumOTO|String} columnType (PenetrationsRateColumnTyp)
// 	 * @property {String} value
// 	 */
//
// 	statics: {
// 		metadata: {
// 			columnType: { dataType: 'BCnPenetrationsRateColumnTyp', name: 'columnType' },
// 			value: { dataType: 'String', name: 'value' },
// 			columnName: { dataType: 'String', name: 'value' },
// 		}
// 	},
//
// 	fields: BC.utils.RecordUtils.convertFieldsToRecord({
// 		columnType: { dataType: 'BCnPenetrationsRateColumnTyp', name: 'columnType' },
// 		value: { dataType: 'String', name: 'value' },
// 		columnName: { dataType: 'String', name: 'value' },
// 	})
// 	// No idProperty for this TO.
// });

/**
 * PenetrationsRate Aktivierungsrate Portlet Controller
 */
Ext.define('HDSM.view.dashboard.PenetrationsRatePortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.hdsmPenetrationsRatePortletController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.LinkUtils',
		'BC.utils.NumberUtils',
		'BC.utils.RequestUtils',
		'Ext.util.Format',
		'HDSM.EnumMetadata',
		'HDSM.i18n'
	],

	uses: [
		'BC.utils.RecordUtils',
		'HDSM.view.dashboard.PenetrationsRatePortletDataItemWithNameOTOModel'
	],

	onRefresh: function () {
		const vm = this.getViewModel();
		const cOption = vm.get('cOption');
		const dOption = vm.get('dOption');
		const constants = HDSM.EnumMetadata.penetrationsRate.PenetrationsRatePortletFilteringEntity.constants;
		const cOptionId = cOption !== null && cOption.id ? cOption.id : cOption;
		if (cOptionId && dOption) {
			if (cOptionId === constants.REGION.name || cOptionId === constants.DISTRIKT.name) {
				this.loadPortletData(dOption);
			} else if (cOptionId === constants.HAENDLER.name) {
				const idHandler = vm.get('selectedIdHaendler');
				if (idHandler) {
					this.loadPortletData(idHandler);
				}
			}
		} else if (cOptionId) {
			if (cOptionId === constants.HAENDLER.name) {
				const idHandler = vm.get('selectedIdHaendler');
				if (idHandler) {
					this.loadPortletData(idHandler);
				} else {
					this.onLoadBasicInfoPortlet();
				}
			} else if (cOptionId === constants.HAENDLERNETZ_GESAMT.name) {
				this.loadPortletData(null);
			} else if (cOptionId === constants.REGION.name || cOptionId === constants.DISTRIKT.name) {
				this.onLoadBasicInfoPortlet();
			}
		} else {
			this.onLoadBasicInfoPortlet();
		}
		this.createLinkPortlet();
	},

	onLoadBasicInfoPortlet: function () {
		const view = this.getView();
		const vm = this.getViewModel();
		const me = this;
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'penetrationsrate/readPortletBasicInfo.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type {HDSM.penetrationsRate.PenetrationsRatePortletBasicInfoOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.get('cOptionPortletStore').setData(data.allowedValuesForFirstComponent);
					vm.set('cOption', data.defaultValueForFirstComponent);
					vm.set('defaultValueForFirstComponent', data.defaultValueForFirstComponent);
					vm.set('defaultValueForSecondComponent', data.defaultValueForSecondComponent);
					vm.set('selectedDate', data.basicInfo.defaultDate);
					vm.set('possibleValues', data.basicInfo.possibleValues);

					let selectedDateStoreData = [
						{ value: data.basicInfo.defaultDate, text: data.basicInfo.defaultDate.replace(/ .*/, '') },
					]

					data.basicInfo.possibleValues.forEach(function (elem) {
						if (data.basicInfo.defaultDate === elem) {
							return;
						}
						selectedDateStoreData.push({ value: elem, text: elem.replace(/ .*/, '') })
					})

					vm.get('selectedDateStore').setData(selectedDateStoreData);

					if (data.firstComponentPermissionLevel) {
						vm.set('firstComponentPermissionLevel', data.firstComponentPermissionLevel);
					}
					if (data.secondComponentPermissionLevels) {
						vm.set('secondComponentPermissionLevels', data.secondComponentPermissionLevels);
					}
					if (data.defaultValueForSecondComponent && data.defaultValueForFirstComponent) {
						vm.set('dOption', data.defaultValueForSecondComponent);
						let valueForLoadPortletData = data.defaultValueForSecondComponent.id;
						me.selectCOption(null, data.defaultValueForFirstComponent, data.defaultValueForSecondComponent);
						if (data.defaultValueForFirstComponent.id ===
							HDSM.EnumMetadata.penetrationsRate.PenetrationsRatePortletFilteringEntity.constants.HAENDLER.name) {
							const view = me.getView();
							const combo = view.lookupReference('hdlCombo');
							if (combo) {
								combo.doQuery(data.defaultValueForSecondComponent.id, false, true);
							}
						} else {
							if (data.defaultValueForFirstComponent.id ===
								HDSM.EnumMetadata.penetrationsRate.PenetrationsRatePortletFilteringEntity.constants.HAENDLERNETZ_GESAMT.name) {
								valueForLoadPortletData = null;
							}
							me.loadPortletData(valueForLoadPortletData);
						}
					} else {
						me.loadPortletData(null);
					}
					view.setLoading(false);
				}
			})
			.done();
	},

	onLoadStore: function (store) {
		const me = this;
		const vm = me.getViewModel();
		// if its first time load data for store and defaultValueForSecondComponent have value
		const isStoreLoadedForDefault = vm.get('isStoreLoadedForDefault');
		const defaultValueForFirstComponent = vm.get('defaultValueForFirstComponent');
		const defaultValueForSecondComponent = vm.get('defaultValueForSecondComponent');
		if (!isStoreLoadedForDefault && defaultValueForSecondComponent && defaultValueForFirstComponent &&
			(defaultValueForFirstComponent.id ===
				HDSM.EnumMetadata.penetrationsRate.PenetrationsRatePortletFilteringEntity.constants.HAENDLER.name)) {
			const view = me.getView();
			const combo = view.lookupReference('hdlCombo');
			const storeItem = store.getAt(0);
			if (combo && storeItem && storeItem.data) {
				const storeData = storeItem.data;
				combo.setSelection(storeData);
				vm.set('isStoreLoadedForDefault', true);
			}
		}
	},

	selectCOption: function (comboBox, newValue, defaultValue) {
		const vm = this.getViewModel();
		const data = newValue.data || newValue;
		vm.set('dOption', null);
		vm.set('selectedIdHaendler', null);
		vm.notify();
		const secondComponentPermissonLevel = vm.get('secondComponentByFirstPermissionLevel');
		if (secondComponentPermissonLevel === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
			// second component is not visible, we should load data immediately
			if (data.id !== HDSM.EnumMetadata.penetrationsRate.PenetrationsRatePortletFilteringEntity.constants.HAENDLER.name) {
				this.loadPortletData(null);
			}
		} else if (data.id === HDSM.EnumMetadata.penetrationsRate.PenetrationsRatePortletFilteringEntity.constants.REGION.name) {
			// we need to load items for second component
			this.loadDOptionRegionOrDistrikte(true, defaultValue);
		} else if (data.id === HDSM.EnumMetadata.penetrationsRate.PenetrationsRatePortletFilteringEntity.constants.DISTRIKT.name) {
			// we need to load items for second component
			this.loadDOptionRegionOrDistrikte(false, defaultValue);
		} else {
			// reset previous value of autoComplete input
			vm.set('autoCompleteComboValue', null);
		}
	},

	loadDOptionRegionOrDistrikte: function (isRegion, defaultValue) {
		const url = isRegion ? 'readRegionen' : 'readDistrikte';
		const me = this;
		const vm = this.getViewModel();
		const portletDataArea = me.lookupReference('PenetrationsRatePortletDataArea');
		portletDataArea.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: `penetrationsrate/${url}.json`,
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				if (result.success && result.data) {
					const data = result.data;
					const store = vm.getStore('dOptionPortletStore');
					vm.getStore('dOptionPortletStore').loadData(data);
					if (defaultValue) {
						const items = store.query(isRegion ? 'idRegion' : 'idDistrikt', defaultValue.id);
						vm.set('dOption', items.getAt(0));
					}
				}
				portletDataArea.setLoading(false);
			})
			.done();
	},

	changeOption: function (comboBox, newValue) {
		this.loadPortletData(newValue);
	},

	changeOptionForNonDOption: function () {
		this.loadPortletData('nonDOption');
	},

	loadPortletData: function (value) {
		const me = this;
		const vm = this.getViewModel();
		const cOption = vm.get('cOption');
		const params = {};
		params.cOption = cOption && cOption.id ? cOption.id : cOption;
		if (value === 'nonDOption') {
			let dOption = vm.get('dOption');
			if (params.cOption === HDSM.EnumMetadata.penetrationsRate.PenetrationsRatePortletFilteringEntity.constants.HAENDLER.name) {
				params.dOption = vm.get('selectedIdHaendler')
			} else {
				params.dOption = dOption !== null && dOption.id ? this.getDOption(dOption) : dOption;
			}
		} else {
			if (params.cOption === HDSM.EnumMetadata.penetrationsRate.PenetrationsRatePortletFilteringEntity.constants.HAENDLERNETZ_GESAMT.name) {
				params.dOption = null
			} else {
				params.dOption = this.getDOption(value);
			}
		}
		params.date = vm.get('selectedDate');

		const portletDataArea = me.lookupReference('PenetrationsRatePortletDataArea');
		portletDataArea.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'penetrationsrate/readPortletData.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {

				if (result.success && result.data) {
					/** @type {HDSM.penetrationsRate.PenetrationsRatePortletDataOTO} */
					const data = result.data;

					let tableData = data.tableData.map(x => {
							/** @type {HDSM.penetrationsRate.PenetrationsRatePortletDataItemWithName} */
							const result = BC.utils.RecordUtils.getByTOMetadata(x, HDSM.view.dashboard.PenetrationsRatePortletDataItemWithNameOTOModel.metadata)

							switch (result.columnType) {
								case HDSM.EnumMetadata.penetrationsRate.PenetrationsRateColumnTyp.constants.GESAMT.name:
									result.rowName = HDSM.i18n.text.DASHBOARD_PENETRATIONSRATEPORTLET_ANZAHL_ENDKUNDEN_AUSLIEFERUNGEN_GESAMT;
									break;

								case HDSM.EnumMetadata.penetrationsRate.PenetrationsRateColumnTyp.constants.LEASING.name:
									result.rowName = HDSM.i18n.text.DASHBOARD_PENETRATIONSRATEPORTLET_AKTIVIERTE_VERTRAGE_BEI_HYUNDAI_LEASING;
									break;

								case HDSM.EnumMetadata.penetrationsRate.PenetrationsRateColumnTyp.constants.FINANCE.name:
									result.rowName = HDSM.i18n.text.DASHBOARD_PENETRATIONSRATEPORTLET_AKTIVIERTE_VERTRAGE_BEI_HYUNDAI_FINANCE;
									break;
								case HDSM.EnumMetadata.penetrationsRate.PenetrationsRateColumnTyp.constants.ANDERE.name:
									result.rowName = HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATETAB_ANDERE_BARGESCHAFT;
									break;
							}

							return result;
						}
					);

					if (tableData.length > 1) {
						tableData[tableData.length - 2].rowName = HDSM.i18n.text.DASHBOARD_PENETRATIONSRATEPORTLET_PENETRATIONSRATE;
						tableData[tableData.length - 1].rowName = Ext.String.format(HDSM.i18n.text.DASHBOARD_PENETRATIONSRATEPORTLET_BENOTIGTE_RATE) + ' ' + Ext.util.Format.number(data.rateValue, BC.utils.NumberUtils.formats.INTEGER) + '%';
					}

					vm.get('tableDataStore').setData(tableData)
				}
				portletDataArea.setLoading(false);
			})
			.done();
	},

	linkRenderer: function (value, metaData, record) {
		let me = this,
			vm = me.getViewModel(),
			columnType = record.get('columnType'),
			backgroundColor = record.get('backgroundColor');

		if (value && columnType && parseInt(value) !== 0) {
			let constants = HDSM.EnumMetadata.penetrationsRate.PenetrationsRatePortletFilteringEntity.constants,
				cOption = vm.get('cOption'),
				cOptionId = cOption !== null && cOption.id ? cOption.id : cOption;

			let dOption = vm.get('dOption');
			let dOptionId = dOption !== null && dOption.id ? this.getDOption(dOption) : dOption;

			let idDistrikt = cOptionId === constants.DISTRIKT.name ? dOptionId : null,
				idHaendler = cOptionId === constants.HAENDLER.name ? vm.get('selectedIdHaendler') : null,
				idRegion = cOptionId === constants.REGION.name ? dOptionId : null,

				selectedDate = vm.get('selectedDate');

			return BC.utils.LinkUtils.generateLink(value.toString(),
				function () {
					/** @type {HDSM.penetrationsRate.PenetrationsRateFahrzeugeFilterITO} */
					const cellData = {
						columnType: columnType,
						idDistrikt: idDistrikt,
						idHaendler: idHaendler,
						idRegion: idRegion,
						statusDatum: selectedDate
					}

					HDSM.view.main.MainTabPanel.openTab({
						xtype: 'hdsmPenetrationsRateFahrzeugeTab',
						viewModel: {
							data: {
								cellData: cellData
							}
						}
					});
				})
		} else if (Ext.isNumeric(value)) {
			return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		} else {
			if (backgroundColor) {
				metaData.style = 'background-color:' + backgroundColor;
			}
			return value;
		}
	},

	openBrowse: function () {
		const cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;
		const permissionEnabled = cPermissionLevel.ENABLED.name;
		let openBrowseCallback;
		let bluelinkAktivierungsrateRecht = BC.Benutzer.rights.BCnPenetrationsRateRecht;
		if (bluelinkAktivierungsrateRecht) {
			if (bluelinkAktivierungsrateRecht.BROWSE.permissionLevel === permissionEnabled) {
				// browse tab
				const xtypeBrowse = this.getView().getPenetrationsRateTabConfig().xtype;
				openBrowseCallback = function () {
					HDSM.view.main.MainTabPanel.openTab(
						{
							xtype: xtypeBrowse,
							isSingleInstance: true
						}
					);
				}
			}
		}
		return openBrowseCallback;
	},

	onButtonClick: function () {
		const openBrowseCallback = this.openBrowse();
		openBrowseCallback();
	},

	onSelectRecord: function (comboBox, selectRecord) {
		const vm = this.getViewModel();
		const currentSelectedIdHaendler = vm.get('selectedIdHaendler');
		const selectedIdHaendler = selectRecord.getData().idHaendler;
		if (selectedIdHaendler !== currentSelectedIdHaendler) {
			vm.set('selectedIdHaendler', selectedIdHaendler);
			this.loadPortletData(selectedIdHaendler);
		}
	},

	/**
	 * Create link for portlet
	 */
	createLinkPortlet: function () {
		const field = this.lookupReference('zumPenetrationsRate');
		let me = this,
			vm = me.getViewModel();
		field.setHtml(
			BC.utils.LinkUtils.generateLink(
				HDSM.i18n.text.view.dashboard.BluelinkAktivierungsratePortlet.XUR_GESAMTLISTE,
				function () {
					let selectedDate = vm.get('selectedDate')

					HDSM.view.main.MainTabPanel.openTab({
						xtype: 'hdsmPenetrationsRate',
						viewModel: {
							data: {
								portletSelectedDate: selectedDate
							}
						}
					});
				}
			));
	},

	getDOption: (value) => {
		let dataForDOption = value;
		if (value && value.getData && value.getData()) {
			const valueData = value.getData();
			if (valueData.idDistrikt) {
				dataForDOption = valueData.idDistrikt;
			} else if (valueData.idRegion) {
				dataForDOption = valueData.idRegion;
			}
		}
		return dataForDOption;
	}
});
