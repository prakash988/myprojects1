/**
 * Customer Care Form ViewModel
 *
 * @author adam.dressler
 * @since 24.01.2018
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerCareFormViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerCareFormViewModel',

	requires: [
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerCareDataOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		mainDealerStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerDealers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					onlyMainDealer: true,
					mandantContext: '{mandantContext}'
				}
			}
		},
		dealerStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerDealers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					onlyMainDealer: false,
					includeMainDealer: true,
					mainDealerId: '{customerCareData.mainDealer}'
				}
			}
		},
		responsibleDealerStore: {
			type: 'bcKeyValueStore',
			url: 'dealer/readDealerPersonList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					dealerId: '{dealerId}',
					query: null, // BL requires this parameter
					mandantContext: '{mandantContext}'
				}
			}
		},
		salesAreaListStore: {
			type: 'bcStore',
			url: 'system/readSalesAreaList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					includeSalesAreaResponsibleKamUsers: true,
					includeSalesAreaResponsibleB2bUsers: false,
					kamSalesArea: true
				}
			}
		},
		customerCareTypeStore: {
			type: 'bcKeyValueStore',
			remoteSort: false,
			remoteFilter: false
		},
		customerClassification: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerClassificationList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

	data: {
		preferredKamSalesAreaComboMB: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
		customerCareTypeComboMB: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
		fieldDescriptorList: null,
		mainDealerId: null,
		dealerId: null,
		customerCareStoreCount: null,
		mandantDealer: null
	},

	formulas: {
		mainDealerComboBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.mainDealerModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.DISABLED
		),

		// editButton
		customerCareDataBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerCareDataModificationPermissionLevel.name
		),

		// where does this belong?
		CustomerCareB2bBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.viewCustomerCareB2bDataPermissionLevel.name
		),

		kamSalesAreaGenerationBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.kamSalesAreaGenerationReportPermissionLevel.name
		),

		preferredKamSalesAreaModificationBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.preferredKamSalesAreaModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.DISABLED
		),

		usedCarDealerTypeBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.viewUsedCarDealerTypeNamePermissionLevel.name
		),

		customerCareTypeBehavior: {
			bind: {
				mandantDealer: '{mandantDealer}',
				mode: '{CustomerCareFormMode}',
				permissionlevel: '{customerCareTypeModificationPermissionLevel}'
			},

			get: function (data) {
				var behavior = {
					hidden: false,
					disabled: false
				};

				if (data.permissionlevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					behavior.hidden = true;
				}

				if (data.permissionlevel === BC.utils.BehaviorUtils.behaviors.DISABLED.name || data.mode === BC.utils.BehaviorUtils.modes.view || data.mandantDealer) {
					behavior.disabled = true;
				}

				return behavior;
			}
		},

		preferredKamSalesAreaBehavior: {
			bind: {
				record: '{customerCareData.kamSalesAreaType}',
				mode: '{CustomerCareFormMode}',
				permissionlevel: '{preferredKamSalesAreaModificationPermissionLevel}'
			},
			get: function (data) {
				var behavior = {
					hidden: false,
					disabled: false
				}, id;
				data.record = data.record || {};
				id = data.record.id ? data.record.id : data.record;

				if (id === PSAFS.EnumMetadata.system.SalesAreaType.constants.MANUALLY.name) {
					behavior.disabled = false;
				} else {
					behavior.disabled = true;
					this.set('customerCareData.preferredKamSalesArea', null);
				}


				if (data.permissionlevel === BC.utils.BehaviorUtils.behaviors.HIDDEN) {
					behavior.hidden = true;
				}

				if (data.permissionlevel === BC.utils.BehaviorUtils.behaviors.DISABLED || data.mode === BC.utils.BehaviorUtils.modes.view) {
					behavior.disabled = true;
				}

				return behavior;
			}
		},

		customerClassificationBehavior: {
			bind: {
				record: '{customerCareData.customerCareType}',
				mode: '{CustomerCareFormMode}',
				permissionlevel: '{customerClassificationModificationPermissionLevel}'
			},
			get: function (data) {
				var behavior = {
					hidden: false,
					disabled: true
				}, id;

				data.record = data.record || {};
				id = data.record.id ? data.record.id : data.record;

				if (data.permissionlevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					behavior.hidden = true;
				}

				if (id === PSAFS.EnumMetadata.system.UserRole.constants.KEY_ACCOUNT_MANAGER.name) {
					behavior.disabled = false;
				} else {
					behavior.disabled = true;
					this.set('customerCareData.customerClassification', null);
				}

				if (data.permissionlevel === BC.utils.BehaviorUtils.behaviors.DISABLED.name || data.mode === BC.utils.BehaviorUtils.modes.view) {
					behavior.disabled = true;
				}

				return behavior;
			}
		},

		responsibleUserComboDisabled: {
			bind: {
				mode: '{CustomerCareFormMode}',
				mandantDealer: '{mandantDealer}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return true
				}

				return data.mandantDealer
			}
		}
	}
});