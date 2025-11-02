/**
 * Customer RrdiNumber Relation DetailDialog ViewModel
 *
 * @author petr.darbujan
 * @since 31.10.2020
 */
Ext.define('PSAFS.view.customer.rrdi.dialog.CustomerRrdiNumberRelationDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerRrdiNumberRelationDetailDialogViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerRrdiNumberKeyValueOTOModel'
	],

	stores: {
		mandantStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableMandantListForNewCustomerRrdiNumberRelation.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}'
				}
			}
		},

		rrdiNumberStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readRrdiNumbers.json',
			model: 'PSAFS.modelGen.customer.CustomerRrdiNumberKeyValueOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					mandantId: '{mandantId}'
				}
			}
		}
	},

	formulas: {
		dialogTitle: function (get) {
			return (get('dialogMode') === BC.utils.BehaviorUtils.modes.create)
				? PSAFS.i18n.text.CREATE_ARCAD_RELATION
				: PSAFS.i18n.text.ARCAD_RELATION_DETAIL;
		},

		fieldSetHidden: function (get) {
			return (get('dialogMode') !== BC.utils.BehaviorUtils.modes.create);
		},

		deactivationBehavior: function (get) {
			return (get('dialogMode') === BC.utils.BehaviorUtils.modes.view && get('relationDetail.customerRrdiNumberRelationDeactivationPermissionLevel') === 'ENABLED')
				? BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},

		infoText: function (get) {
			return Ext.String.format(
				PSAFS.i18n.text.customer.rrdi.dialog.INFOTEXT,
				get('marketName')); //"marketName is located in MainViewModel
		},

		saveButtonBehavior: function (get) {
			const dialogMode = get('dialogMode'),
				viewLinkedCustomerPermissionLevel = get('viewLinkedCustomerPermissionLevel');

			return (dialogMode === BC.utils.BehaviorUtils.modes.create)
				? (viewLinkedCustomerPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},

		linkedCustomerBehavior: function (get) {
			const dialogMode = get('dialogMode'),
				viewLinkedCustomerPermissionLevel = get('viewLinkedCustomerPermissionLevel');

			return (dialogMode === BC.utils.BehaviorUtils.modes.create)
				? (viewLinkedCustomerPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN
				: BC.utils.BehaviorUtils.behaviors.HIDDEN;
		},

		sharedRelationBehavior: {
			bind: '{relationDetail.viewSharedCustomerRrdiNumberWarningPermissionLevel}',
			get(permissionLevel) {
				return (BC.utils.BehaviorUtils.behaviors[permissionLevel] || BC.utils.BehaviorUtils.behaviors.HIDDEN);
			}
		}
	},

	data: {
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		customerRrdiNumberId: null,

		mandantId: null,
		rrdiNumber: null,
		selectedRrdiMember: null,
		relationDetail: null,
		viewLinkedCustomerPermissionLevel: null
	}
});
