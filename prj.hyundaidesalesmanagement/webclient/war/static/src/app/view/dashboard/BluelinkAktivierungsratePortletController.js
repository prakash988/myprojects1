/**
 * Bluelink Aktivierungsrate Portlet Controller
 *
 * @author mariia.myhulia
 * @since 14.07.2023
 */
Ext.define('HDSM.view.dashboard.BluelinkAktivierungsratePortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.hdsmBluelinkAktivierungsratePortletController',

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

	onRefresh: function () {
		const vm = this.getViewModel();
		const cOption = vm.get('cOption');
		const dOption = vm.get('dOption');
		const constants = HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants;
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
				url: 'bluelinkaktivierungsrate/readPortletBasicInfo.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type {HDSM.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletBasicInfoOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.get('cOptionPortletStore').setData(data.allowedValuesForFirstComponent);
					vm.set('cOption', data.defaultValueForFirstComponent);
					vm.set('defaultValueForFirstComponent', data.defaultValueForFirstComponent);
					vm.set('defaultValueForSecondComponent', data.defaultValueForSecondComponent);
					vm.set('selectedDate', data.basicInfo.defaultDate);
					vm.set('possibleValues', data.basicInfo.possibleValues);
					vm.set('showDelivered', data.basicInfo.showDeliveredDefault);
					//selectedDateStore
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
							HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants.HAENDLER.name) {
							const view = me.getView();
							const combo = view.lookupReference('hdlCombo');
							if (combo) {
								combo.doQuery(data.defaultValueForSecondComponent.id, false, true);
							}
						} else {
							if (data.defaultValueForFirstComponent.id ===
								HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants.HAENDLERNETZ_GESAMT.name) {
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
				HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants.HAENDLER.name)) {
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
			if (data.id !== HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants.HAENDLER.name) {
				this.loadPortletData(null);
			}
		} else if (data.id === HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants.REGION.name) {
			// we need to load items for second component
			this.loadDOptionRegionOrDistrikte(true, defaultValue);
		} else if (data.id === HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants.DISTRIKT.name) {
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
		const portletDataArea = me.lookupReference('BluelinkAktivierungsratePortletDataArea');
		portletDataArea.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: `bluelinkaktivierungsrate/${url}.json`,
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
			if (params.cOption === HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants.HAENDLER.name) {
				params.dOption = vm.get('selectedIdHaendler')
			} else {
				params.dOption = dOption !== null && dOption.id ? this.getDOption(dOption) : dOption;
			}
		} else {
			if (params.cOption === HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants.HAENDLERNETZ_GESAMT.name) {
				params.dOption = null
			} else {
				params.dOption = this.getDOption(value);
			}
		}
		params.date = vm.get('selectedDate');
		params.showDelivered = vm.get('showDelivered').id ? vm.get('showDelivered').id : vm.get('showDelivered');

		const portletDataArea = me.lookupReference('BluelinkAktivierungsratePortletDataArea');
		portletDataArea.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'bluelinkaktivierungsrate/readPortletData.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {

				if (result.success && result.data) {
					const data = result.data;
					let linksTplData = [];
					let istHdlzulKfzNichtAktiv = `${Ext.String.format(HDSM.i18n.text.dashboard.BluelinkAktivierungsratePortlet.links.ISTHDLZULKFZNICHTAKTIV, me.linkRenderer(data.istHdlzulKfzNichtAktiv))}`;
					linksTplData.push(istHdlzulKfzNichtAktiv)
					let istKunzulKfzNichtAktiv = `${Ext.String.format(HDSM.i18n.text.dashboard.BluelinkAktivierungsratePortlet.links.ISTKUNZULKFZNICHTAKTIV, me.linkRenderer(data.istKunzulKfzNichtAktiv))}`;
					linksTplData.push(istKunzulKfzNichtAktiv)
					let istKunzulAppNichtAktiv = `${Ext.String.format(HDSM.i18n.text.dashboard.BluelinkAktivierungsratePortlet.links.ISTKUNZULAPPNICHTAKTIV, me.linkRenderer(data.istKunzulAppNichtAktiv))}`;
					linksTplData.push(istKunzulAppNichtAktiv)

					vm.set('linksTplData', linksTplData)

					vm.get('tableDataStore').setData(data.tableData)
				}
				portletDataArea.setLoading(false);
			})
			.done();
	},

	linkRenderer: function (value) {
		let me = this,
			vm = me.getViewModel();

		if (value && value.columnType && parseInt(value.value) !== 0) {
			let constants = HDSM.EnumMetadata.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletFilteringEntity.constants,
				cOption = vm.get('cOption'),
				cOptionId = cOption !== null && cOption.id ? cOption.id : cOption;

			let dOption = vm.get('dOption');
			let dOptionId = dOption !== null && dOption.id ? this.getDOption(dOption) : dOption;

			let idDistrikt = cOptionId === constants.DISTRIKT.name ? dOptionId : null,
				idHaendler = cOptionId === constants.HAENDLER.name ? vm.get('selectedIdHaendler') : null,
				idRegion = cOptionId === constants.REGION.name ? dOptionId : null,

				selectedDate = vm.get('selectedDate'),
				showDelivered = vm.get('showDelivered');

			return BC.utils.LinkUtils.generateLink(Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.INTEGER),
				function () {
					/** @type {HDSM.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeFilterITO} */
					const cellData = {
						columnType: value.columnType,
						idDistrikt: idDistrikt,
						idHaendler: idHaendler,
						idRegion: idRegion,
						statusDatum: selectedDate,
						showOnlyDelivered: showDelivered
					}

					HDSM.view.main.MainTabPanel.openTab({
						xtype: 'hdsmBluelinkFahrzeugeTab',
						viewModel: {
							data: {
								cellData: cellData
							}
						}
					});
				})
		} else {
			if (value.format) {
				return Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
			}
			return value.value;
		}
	},

	openBrowse: function () {
		const cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;
		const permissionEnabled = cPermissionLevel.ENABLED.name;
		let openBrowseCallback;
		let bluelinkAktivierungsrateRecht = BC.Benutzer.rights.BCnBluelinkAktivierungsrateRecht;
		if (bluelinkAktivierungsrateRecht) {
			if (bluelinkAktivierungsrateRecht.BROWSE.permissionLevel === permissionEnabled) {
				// browse tab
				const xtypeBrowse = this.getView().getBluelinkAktivierungsrateTabConfig().xtype;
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
		const field = this.lookupReference('zumBluelinkAktivierungsrate');
		let me = this,
			vm = me.getViewModel();
		field.setHtml(
			BC.utils.LinkUtils.generateLink(
				HDSM.i18n.text.view.dashboard.BluelinkAktivierungsratePortlet.XUR_GESAMTLISTE,
				function () {
					let selectedDate = vm.get('selectedDate'),
						showDelivered = vm.get('showDeliveredSelection').data;

					HDSM.view.main.MainTabPanel.openTab({
						xtype: 'hdsmBluelinkAktivierungsrate',
						viewModel: {
							data: {
								portletSelectedDate: selectedDate,
								portletShowDelivered: showDelivered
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
