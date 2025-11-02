/**
 * ContactDetailTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 27-12-2017
 */
Ext.define('PSAFS.view.contact.ContactDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsContactDetailTabViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.contact.ContactDetailOTOModel'
	],

	stores: {
		contactDealersStore: {
			type: 'bcKeyValueStore',
			url: 'contact/readContactDealers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		contactCustomersStore: {
			type: 'bcKeyValueStore',
			url: 'contact/readContactCustomers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		responsibleUserStore: {
			type: 'bcKeyValueStore',
			url: 'system/readUsers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		contactCategoryStore: {
			type: 'bcKeyValueStore',
			url: 'contact/readContactCategoryList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					contactTargetType: '{contactTargetType}',
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

	formulas: {
		prepareContactForCloseBtnModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.plannedContactClosingPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),

		generateContactBtnModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactReportGenerationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),

		editBtnModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		deleteBtnModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		contactTargetType: {
			bind: '{contactDetailData}',
			/**
			 * @param {PSAFS.contact.ContactDetailOTO} contactDetailData
			 */
			get: function (contactDetailData) {
				var contactTargetType = Ext.isObject(contactDetailData) ? contactDetailData.contactTargetType : null;

				return Ext.isObject(contactTargetType) ? contactTargetType.id : contactTargetType;
			}
		},

		contactStateId: {
			bind: '{contactDetailData}',
			/**
			 * @param {PSAFS.contact.ContactDetailOTO} contactDetailData
			 */
			get: function (contactDetailData) {
				var contactState = Ext.isObject(contactDetailData) ? contactDetailData.contactState : null;

				return Ext.isObject(contactState) ? contactState.id : contactState;
			}
		},

		isDealerData: {
			bind: '{contactDetailData}',
			/**
			 * @param {PSAFS.contact.ContactDetailOTO} data
			 */
			get: function (data) {
				if (Ext.isObject(data)) {
					return Ext.isEmpty(data.customerId);
				}
			}
		},

		dealerComboHidden: {
			bind: '{dialogRecord}',
			/**
			 * @param {PSAFS.contact.NewContactForModificationOTO} data
			 */
			get: function (data) {

				if(Ext.isObject(data)){
					return Ext.isObject(data.customer);
				}
			}
		},

		otherMandantName: {
			bind: '{mandantContext}',
			get: function (mandantContext) {
				if(Ext.isEmpty(mandantContext)){
					mandantContext = BC.User.mandantContext;
				}
				return  mandantContext === PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.itemCode ?
					PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.name : PSAFS.EnumMetadata.system.Mandant.constants.PEUGEOT.name
			}
		},

		maxDate: {
			bind: '{contactStateId}',
			get: function (contactStateId) {
				return contactStateId === PSAFS.EnumMetadata.contact.ContactState.constants.CLOSED.name ? new Date() : null;
			}
		},

		minDate: {
			bind: '{contactStateId}',
			get: function (contactStateId) {
				return contactStateId === PSAFS.EnumMetadata.contact.ContactState.constants.CLOSED.name ? null : new Date();
			}
		}
	},

	data: {
		dataId: null,
		customerId: null,
		dealerId: null,
		contactDetailData: null,
		dialogRecord: null,
		contactTargetType: null,
		selectedRecord: null,
		isContactTargetTypeDisabled: true,
		isCustomerComboDisabled: true,
		isContactStateDisabled: true,
		contactEndDateForNew: null,
		isClosedContactBtnClick: false,
		resolveOtherMandantCustomerLink: true,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		contactDetailTabMode: BC.utils.BehaviorUtils.modes.view
	}
});