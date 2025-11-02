/**
 * Controller for MeineFzgPortlet
 *
 * @author solan
 * @since 30-Oct-19
 */
/**
 * Report-Archiv Portlet controller
 *
 * @author solan
 * @since 24-07-2019
 */
Ext.define('HDSM.view.dashboard.MeineFzgPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.hdsmMeineFzgPortletController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.LinkUtils',
		'BC.utils.NumberUtils',
		'BC.utils.RequestUtils',
		'Ext.util.Format',
		'HDSM.i18n',
		'HDSM.EnumMetadata'
	],

	onRefresh: function () {
		const vm = this.getViewModel();
		const cOption = vm.get('cOption');
		const dOption = vm.get('dOption');
		const constants = HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants;
		const cOptionId = cOption !== null && cOption.id ? cOption.id : cOption;
		if (cOptionId && dOption) {
			if (cOptionId === constants.REGION.name || cOptionId === constants.DISTRIKT.name) {
				this.loadPortletData(dOption);
			} else if (cOptionId === constants.HAENDLER_GRUPPE.name || cOptionId === constants.HAENDLER.name) {
				const idHandler = vm.get('selectedIdHaendler');
				if (idHandler) {
					this.loadPortletData(idHandler);
				}
			}

		} else if (cOptionId) {
			if (cOptionId === constants.HAENDLER_GRUPPE.name || cOptionId === constants.HAENDLER.name) {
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
				url: 'meineFzg/readPortletBasicInfo.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type {HDSM.meinefzg.MeineFzgPortletBasicInfoOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.get('cOptionPortletStore').setData(data.allowedValuesForFirstComponent);
					vm.set('cOption', data.defaultValueForFirstComponent);
					vm.set('defaultValueForFirstComponent', data.defaultValueForFirstComponent);
					vm.set('defaultValueForSecondComponent', data.defaultValueForSecondComponent);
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
							HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.HAENDLER_GRUPPE.name ||
							data.defaultValueForFirstComponent.id ===
							HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.HAENDLER.name) {
							const view = me.getView();
							const combo = view.lookupReference('hdlCombo');
							if (combo) {
								combo.doQuery(data.defaultValueForSecondComponent.id, false, true);
							}
						} else {
							if (data.defaultValueForFirstComponent.id ===
								HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.HAENDLERNETZ_GESAMT.name) {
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
				HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.HAENDLER.name ||
				defaultValueForFirstComponent.id ===
				HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.HAENDLER_GRUPPE.name)) {
			const view = me.getView();
			const combo = view.lookupReference('hdlCombo');
			const storeItem = store.getAt(0);
			if (combo && storeItem && storeItem.data) {
				const storeData = storeItem.data;
				combo.setSelection(storeData);
				vm.set('isStoreLoadedForDefault', true);
				me.loadPortletData(storeData.haendlerNummer);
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
			this.loadPortletData(null);
		} else if (data.id === HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.REGION.name) {
			// we need to load items for second component
			this.loadDOptionRegionOrDistrikte(true, defaultValue);
		} else if (data.id === HDSM.EnumMetadata.meinefzg.MeineFzgPortletFilteringEntity.constants.DISTRIKT.name) {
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
		const portletDataArea = me.lookupReference('meineFzgPortletDataArea');
		portletDataArea.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: `meineFzg/${url}.json`,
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

	selectDOption: function (comboBox, newValue) {
		this.loadPortletData(newValue);
	},

	loadPortletData: function (value) {
		const me = this;
		const vm = this.getViewModel();
		const cOption = vm.get('cOption');
		const view = this.getView();
		const params = {};
		params.cOption = cOption && cOption.id ? cOption.id : cOption;
		params.dOption = this.getDOption(value);
		const meineFzgPortletDataContainer = view.lookupReference('meineFzgPortletDataContainer');
		const portletDataArea = me.lookupReference('meineFzgPortletDataArea');
		portletDataArea.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'meineFzg/readPortletData.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				if (result.success && result.data) {
					/** @type {HDSM.meinefzg.MeineFzgPortletDataOTO} */
					const data = result.data;
					vm.set('meineFzgData', data.rows);
					meineFzgPortletDataContainer.fireEvent('addItemsToContainer', data.rows, meineFzgPortletDataContainer);
				}
				portletDataArea.setLoading(false);
			})
			.done();
	},

	openBrowse: function (withParams, value = {}) {
		const me = this;
		const vm = this.getViewModel();
		const cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;
		const permissionEnabled = cPermissionLevel.ENABLED.name;
		let openBrowseCallback;
		let meineFzgRight = BC.Benutzer.rights.BCnMeineFahrzeugeRecht;
		if (meineFzgRight) {
			if (meineFzgRight.BROWSE.permissionLevel === permissionEnabled) {
				// browse tab
				const xtypeBrowse = this.getView().getMeineFzgBrowseTabConfig().xtype;
				openBrowseCallback = function () {
					HDSM.view.main.MainTabPanel.openTab(
						withParams ?
							me.createTabConfig(xtypeBrowse, value) :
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

	onButtonClick: function (btn) {
		const openBrowseCallback = this.openBrowse(false);
		openBrowseCallback();
	},

	openTabFromLink: function () {
		return this.openBrowse(false);
	},

	/**
	 * create tab config, return object
	 * @param xtype
	 * @param value
	 */
	createTabConfig: function (xtype, value = null) {
		const vm = this.getViewModel();
		let mergedTabConfig = {};
		let defaultTabConfig = {
			xtype: xtype
		};
		if (value) {
			mergedTabConfig = Object.assign({
				viewModel: {
					data: {
						filteringEntity: value.filteringEntity,
						filterValue: value.secondComponentValue,
						gridConfigCode: value.viewType
					}
				}
			}, defaultTabConfig);
		} else {
			mergedTabConfig = defaultTabConfig;
		}
		return mergedTabConfig;
	},

	onSelectRecord: function (comboBox, selectRecord) {
		const vm = this.getViewModel();
		const currentSelectedIdHaendler = vm.get('selectedIdHaendler');
		const selectedIdHaendler = selectRecord.getData().haendlerNummer;
		if (selectedIdHaendler !== currentSelectedIdHaendler) {
			vm.set('selectedIdHaendler', selectedIdHaendler);
			this.loadPortletData(selectedIdHaendler);
		}
	},

	/**
	 * Create link for portlet
	 */
	createLinkPortlet: function () {
		const field = this.lookupReference('zumMeineFzg');
		field.setHtml(
			BC.utils.LinkUtils.generateLink(
				HDSM.i18n.text.ZUR_GESAMLISTE,
				this.openTabFromLink()
			));
	},

	openTabFromMeineFzgLink: function (value) {
		return this.openBrowse(true, value);
	},

	meineFzgLinksRenderer: function (value, field) {
		return BC.utils.LinkUtils.generateLink(
			Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.INTEGER),
			this.openTabFromMeineFzgLink(value)
		);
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
