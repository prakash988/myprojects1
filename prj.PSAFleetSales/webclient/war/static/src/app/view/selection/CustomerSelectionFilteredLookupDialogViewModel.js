/**
 * CustomerSelectionFilteredLookupDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 21-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionFilteredLookupDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerSelectionFilteredLookupDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.modelGen.GroupedKeyValueOTOModel',
		'BC.store.KeyValueStore',
		'BC.store.LocalizedEnumStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.dealer.DealerItemOTOModel',
		'PSAFS.modelGen.system.UserKeyValueOTOModel'
	],

	stores: {
		customerSelectionTypesStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readCustomerSelectionTypes.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		dealerGridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.dealer.DealerItemOTOModel',
			proxy: {
				type: 'memory'
			}
		},

		responsiblePersonGridStore: {
			type: 'bcGridStore',
			proxy: {
				type: 'memory'
			},
			model: 'PSAFS.modelGen.system.UserKeyValueOTOModel'
		},

		addressTypeStore: {
			type: 'bcLocalizedEnumStore',
			enumName: PSAFS.EnumMetadata.customer.CustomerType.systemName
		},
		selectedAddressTypeStore: {
			listeners: {
				datachanged : 'onSelectedStoreDatachanged'
			}
		},

		interestTypeStore: {
			type: 'bcStore',
			url: 'customer/readAvailableCustomerInterests.json',
			model: 'BC.modelGen.GroupedKeyValueOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerInterestType: '{customerInterestType}',
					mandantContext: '{mandantContext}'
				}
			}
		},
		selectedInterestTypeStore: {
			listeners: {
				datachanged : 'onSelectedStoreDatachanged'
			}
		},

		customerBranchesStore: {
			type: 'bcStore',
			url: 'customer/readAvailableCustomerBranches.json',
			model: 'BC.modelGen.GroupedKeyValueOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},
		selectedBranchesStore: {
			listeners: {
				datachanged : 'onSelectedStoreDatachanged'
			}
		},

		kamStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableResponsibleSalesAreaUsers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},
		selectedKamStore: {
			listeners: {
				datachanged : 'onSelectedStoreDatachanged'
			}
		},

		zipStore: {
			type: 'bcPrimitiveValueStore',
			proxy: {
				type: 'memory'
			}
		},

		responsiblePersonStore: {
			type: 'bcStore',
			url: 'customer/readResponsiblePersonsList.json',
			model: 'PSAFS.modelGen.system.UserKeyValueOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

	formulas: {
		customerInterestType: {
			bind: '{selectedSelectionType}',
			get: function (selectedSelectionType) {
				var data = Ext.isEmpty(selectedSelectionType) ? selectedSelectionType : selectedSelectionType.getData(),
				selectionType = Ext.isObject(data) ? data.id : null;

				if(selectionType){
					return selectionType === PSAFS.EnumMetadata.customer.selection.CustomerSelectionType.constants.CUSTOMER_PERSON.name ?
						selectionType : PSAFS.EnumMetadata.customer.selection.CustomerSelectionType.constants.CUSTOMER.name
				}
			}
		},

		responsiblePersonDisabled: {
			bind: '{selectedSelectionType}',
			get: function (selectedSelectionType) {
				var data = Ext.isEmpty(selectedSelectionType) ? selectedSelectionType : selectedSelectionType.getData(),
					selectionType = Ext.isObject(data) ? data.id : null;

				if(selectionType){
					return selectionType !== PSAFS.EnumMetadata.customer.selection.CustomerSelectionType.constants.CUSTOMER.name
				}
			}
		}
	},

	data: {
		filterResult: null,
		saveBtnText: null,
		customerTypes: null,
		interestTypes: null,
		selectedDealerItem: null,
		selectedSelectionType: null,
		zipSelectorDialogDialogMode: BC.utils.BehaviorUtils.modes.edit,
		saveBtnModeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,

		isPhoneNotAllowed: null,
		isMobileNotAllowed: null,
		isEmailNotAllowed: null,
		isPostNotAllowed: null,

		byDealer: false,
		isCustomerTypeChecked: false,
		isInterestTypeChecked: false,
		isBranchChecked: false,
		isKamChecked: false,
		isConsentChecked: false,
		isZipChecked: false,
		byResponsiblePerson: false
	}
});