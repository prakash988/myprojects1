/**
 * Controller for MeineAnfragenPortlet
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
Ext.define('HDSM.view.dashboard.MeineAnfragenPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.hdsmMeineAnfragenPortletController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.LinkUtils',
		'BC.utils.NumberUtils',
		'BC.utils.RequestUtils',
		'Ext.util.Format',
		'HDSM.i18n',
		'HDSM.EnumMetadata'
	],

	uses: [
		'BC.i18n'
	],

	onRefresh: function () {
		const vm = this.getViewModel();
		const cOption = vm.get('cOption');  //rolle
		const dOption = vm.get('dOption');  // region/distrikt
		const constants = HDSM.EnumMetadata.anfrage.MeineAnfragePortletFilteringEntity.constants;
		const cOptionId = cOption !== null && cOption.id ? cOption.id : cOption;

		if (cOptionId && dOption) {
			if (cOptionId === constants.REGION_DIRECTOR.name || cOptionId === constants.DISTRICT_DIRECTOR.name) {
				this.loadPortletData(dOption);
			} else {
				this.loadPortletData(null);
			}
		} else if (cOptionId) {
			if (cOptionId === constants.REGION_DIRECTOR.name || cOptionId === constants.DISTRICT_DIRECTOR.name) {
				this.onLoadBasicInfoPortlet();
			} else {
				this.loadPortletData(null);
			}
		} else {
			this.onLoadBasicInfoPortlet();
		}
	},

	onLoadBasicInfoPortlet: function () {
		const view = this.getView();
		const vm = this.getViewModel();
		const me = this;
		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/readPortletBasicInfo.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type {HDSM.anfrage.MeineAnfragePortletBasicInfoOTO}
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
						const valueForLoadPortletData = data.defaultValueForSecondComponent.id;
						me.selectCOption(null, data.defaultValueForFirstComponent, data.defaultValueForSecondComponent);
						me.loadPortletData(valueForLoadPortletData);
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
				HDSM.EnumMetadata.anfrage.MeineAnfragePortletFilteringEntity.constants.HAENDLER.name ||
				defaultValueForFirstComponent.id ===
				HDSM.EnumMetadata.anfrage.MeineAnfragePortletFilteringEntity.constants.HAENDLER_GRUPPE.name)) {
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
		vm.notify();
		const secondComponentPermissonLevel = vm.get('secondComponentByFirstPermissionLevel');
		if (secondComponentPermissonLevel === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
			// second component is not visible, we should load data immediately
			this.loadPortletData(null);
		} else if (data.id === HDSM.EnumMetadata.anfrage.MeineAnfragePortletFilteringEntity.constants.REGION_DIRECTOR.name) {
			// we need to load items for second component
			this.loadDOptionRegionOrDistrikte(true, defaultValue);
		} else if (data.id === HDSM.EnumMetadata.anfrage.MeineAnfragePortletFilteringEntity.constants.DISTRICT_DIRECTOR.name) {
			// we need to load items for second component
			this.loadDOptionRegionOrDistrikte(false, defaultValue);
		}
	},

	loadDOptionRegionOrDistrikte: function (isRegion, defaultValue) {
		const url = isRegion ? 'readRegionen' : 'readDistrikte';
		const me = this;
		const vm = this.getViewModel();
		const portletDataArea = me.lookupReference('meineAnfragenPortletDataArea');
		portletDataArea.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: `anfrage/${url}.json`,
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				if (result.success && result.data) {
					const data = result.data;
					const store = vm.getStore('dOptionPortletStore');
					store.loadData(data);

					const items = (defaultValue && defaultValue.id != null)
						? store.query(isRegion ? 'idRegion' : 'idDistrikt', defaultValue.id)
						: store;
					vm.set('dOption', items.getAt(0));

					setTimeout(function () {
						me.onRefresh()
					}, 0);  // timeout because busy icon
				}

			})
			.always(portletDataArea.setLoading.bind(portletDataArea, false))
			.done();
	},

	selectDOption: function (comboBox, newValue) {
		this.loadPortletData(newValue);
	},

	/**
	 * @param value dOption
	 */
	loadPortletData: function (value) {
		const me = this;
		const vm = this.getViewModel();
		const cOption = vm.get('cOption');
		const view = this.getView();
		const params = {};
		params.cOption = cOption && cOption.id ? cOption.id : cOption;
		params.dOption = this.getDOption(value);
		const meineAnfragenPortletDataContainer = view.lookupReference('meineAnfragenPortletDataContainer');
		const portletDataArea = me.lookupReference('meineAnfragenPortletDataArea');
		portletDataArea.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/readPortletData.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				if (result.success && result.data) {
					/** @type {HDSM.anfrage.MeineAnfragePortletDataOTO} */
					const data = result.data;
					vm.set('meineAnfragenData', data.rows);
					meineAnfragenPortletDataContainer.fireEvent('addItemsToContainer', data.rows, meineAnfragenPortletDataContainer);
				}
				portletDataArea.setLoading(false);
			})
			.done();
	},

	openBrowse: function (withParams, value = {}) {
		const me = this;
		const cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;
		const permissionEnabled = cPermissionLevel.ENABLED.name;
		let openBrowseCallback;
		let meineAnfragenRight = BC.Benutzer.rights.BCnMeineFahrzeugeRecht;
		if (meineAnfragenRight) {
			if (meineAnfragenRight.BROWSE.permissionLevel === permissionEnabled) {
				// browse tab
				const xtypeBrowse = this.getView().getMeineAnfragenBrowseTabConfig().xtype;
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

	onButtonClick: function () {
		const openBrowseCallback = this.openBrowse(false);
		openBrowseCallback();
	},

	/**
	 * create tab config, return object
	 * @param xtype
	 * @param value
	 */
	createTabConfig: function (xtype, value = null) {
		let mergedTabConfig,
			defaultTabConfig = {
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

	openTabFromMeineAnfragenLink: function (value) {
		return this.openBrowse(true, value);
	},

	meineAnfragenLinksRenderer: function (value) {
		return BC.utils.LinkUtils.generateLink(
			Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.INTEGER),
			this.openTabFromMeineAnfragenLink(value)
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
