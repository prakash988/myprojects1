/**
 * Benutzer detail tab controller
 *
 * @author Jakub Moravec
 * @since 27.07.2020
 */
Ext.define('HDSM.view.admin.benutzer.BenutzerDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmBenutzerDetailTabController',
	requires: [
		'BC.i18n',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.admin.BenutzerDetailOTOModel'
	],

	onRefresh: function () {
		const me = this,
			  view = this.getView(),
			  vm = this.getViewModel(),
			  detailMetadata = HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata,
		      benutzer = vm.getData('idBenutzer');

		vm.getStore('rollenGridStore').removeAll();
		vm.getStore('distrikteGridStore').removeAll();
		vm.getStore('regionenGridStore').removeAll();

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/readBenutzerDetail.json',
				tContext: vm.get('tContext'),
				params: { idBenutzer: benutzer }
			})
			.then(function (result) {
				/** @type {HDSM.admin.BenutzerDetailOTO} */
				const data = result.data;
				let success = result.success;
				if (success && data) {
					vm.set('benutzerDetailRecord', data);
					vm.set('idBenutzer', data.idBenutzer);
					me.lastIdBenutzer = data.idBenutzer;
					const benutzerRollen = data.benutzerRolleList;
					const benutzerDistrikte = data.benutzerDistriktList;
					const benutzerRegionen = data.benutzerRegionList;
					if (benutzerRollen.length) {
						vm.getStore('rollenGridStore').setData(benutzerRollen);
					}

					if (benutzerDistrikte.length) {
						vm.getStore('distrikteGridStore').setData(benutzerDistrikte);
					}

					if (benutzerRegionen.length) {
						vm.getStore('regionenGridStore').setData(benutzerRegionen);
					}
					vm.set('distrikteModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly);
					vm.set('regionenModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly);
					const benutzerModificationPermissionLevel = detailMetadata.benutzerModificationPermissionLevel.name;
					vm.set(benutzerModificationPermissionLevel, data.benutzerModificationPermissionLevel);
				}
				view.setLoading(false);
			})
			.done();
	},

	onEdit: function () {
		const mode = BC.utils.BehaviorUtils.modes.edit;
		const vm = this.getViewModel();
		vm.set('masterTabMode', mode);
		const rollenStore = vm.get('rollenGridStore');
		let isDL = false;
		let isRGL = false;
		rollenStore.each(function (rec) {
			/** @type {BC.KeyValueOTO} */
			const recData = rec.data;
			if (recData.id === HDSM.EnumMetadata.system.BenutzerRolle.constants.DISTRICT_DIRECTOR.name) {
				isDL = true;
			}
			if (recData.id === HDSM.EnumMetadata.system.BenutzerRolle.constants.REGION_DIRECTOR.name) {
				isRGL = true;
			}
		});

		if (isDL) {
			vm.set('distrikteModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly);
		} else {
			vm.set('distrikteModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		}

		if (isRGL) {
			vm.set('regionenModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly);
		} else {
			vm.set('regionenModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		}
	},

	onCancel: function (btn) {
		const vm = this.getViewModel(),
			  mode = vm.get('masterTabMode');
		const me = this;

		if (mode === BC.utils.BehaviorUtils.modes.edit) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.getViewModel().set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
					}
				}
			);
		}
	},

	onSave: function (btn) {
		this.getParams();
		const me = this;
		const view = this.getView();
		let vm = this.getViewModel();
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'admin/updateBenutzer.json',
				tContext: vm.get('tContext'),
				params: me.getParams()
			})
			.then(function (result) {
				if (result.success) {
					vm.set('benutzerDetailRecord', null);
					view.setLoading(false);
					vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
				view.setLoading(false);
			})
			.done();
	},

	getParams: function () {
		const vm = this.getViewModel();
		const rollenStore = vm.get('rollenGridStore');
		const distrikteStore = vm.get('distrikteGridStore');
		const regionenStore = vm.get('regionenGridStore');
		const rollenStoreList = rollenStore.getSimpleDataArray();
		const distrikteStoreList = distrikteStore.getSimpleDataArray();
		const regionenStoreList = regionenStore.getSimpleDataArray();
		const params = {};

		const metadata = HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata;
		params.idBenutzer = vm.get(`benutzerDetailRecord.${metadata.idBenutzer.name}`);
		params.changeTimestamp = vm.get(`benutzerDetailRecord.${metadata.changeTimestamp.name}`);
		params.benutzerRolleList = [];
		params.benutzerDistriktList = [];
		params.benutzerRegionList = [];

		params.benutzerRolleList = rollenStoreList.map(/** @param {BC.KeyValueOTO} record*/record => {
			return {
				benutzerRolle: {
					id: record.id

				}
			}
		});

		params.benutzerDistriktList = distrikteStoreList.map(/** @param {HDSM.admin.DistriktOTO} record*/record => {
			return {
				idDistrikt: record.idDistrikt,
				code: record.code,
				regionId: record.regionId
			}
		});

		params.benutzerRegionList = regionenStoreList.map(/** @param {HDSM.admin.RegionOTO} record*/record => {
			return {
				idRegion: record.idRegion,
				name: record.name,
			}
		});

		return BC.utils.RequestUtils.encodeRequestParams(params);
	},

	onShowSelectList: function (multiSelector, storeName) {
		const me = this;
		const vm = me.getViewModel();
		const store = vm.get(storeName + 'ComboStore');
		const searchPopup = multiSelector.searchPopup;

		store.reload();
		multiSelector.onShowSearch.call(multiSelector);

		if (!searchPopup) {
			if (storeName === 'rollen') {
				multiSelector.searchPopup.lookupReference('searchGrid').getSelectionModel().on('select', this.onSelectRolle.bind(this));
				multiSelector.searchPopup.lookupReference('searchGrid').getSelectionModel().on('beforedeselect', this.onBeforeDeselectRolle.bind(this));
			}
		}
	},

	onSelectRolle: function (model, record) {
		let vm = this.getViewModel();
		/** @type {BC.KeyValueOTO} */
		const d = record.data;
		if (d.id === HDSM.EnumMetadata.system.BenutzerRolle.constants.REGION_DIRECTOR.name) {
			vm.set('regionenModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly);
		}
		if (d.id === HDSM.EnumMetadata.system.BenutzerRolle.constants.DISTRICT_DIRECTOR.name) {
			vm.set('distrikteModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly);
		}
	},

	onBeforeDeselectRolle: function (model, record) {
		let vm = this.getViewModel();
		const rolleMetadata = BC.modelGen.KeyValueOTOModel.metadata;
		const rolleConstants = HDSM.EnumMetadata.system.BenutzerRolle.constants;
		/** @type {BC.KeyValueOTO} */
		const d = record.data;
		if (d.id === rolleConstants.REGION_DIRECTOR.name) {
			this.removeObjectDescriptions(rolleConstants.REGION_DIRECTOR.name);
			vm.set('regionenModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		}
		if (d.id === rolleConstants.DISTRICT_DIRECTOR.name) {
			this.removeObjectDescriptions(rolleConstants.DISTRICT_DIRECTOR.name);
			vm.set('distrikteModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		}
	},

	removeObjectDescriptions: function (rolle) {
		const vm = this.getViewModel();
		if (rolle === HDSM.EnumMetadata.system.BenutzerRolle.constants.DISTRICT_DIRECTOR.name) {
			vm.get('distrikteGridStore').removeAll();
		}

		if (rolle === HDSM.EnumMetadata.system.BenutzerRolle.constants.REGION_DIRECTOR.name) {
			vm.get('regionenGridStore').removeAll();
		}
	}
});