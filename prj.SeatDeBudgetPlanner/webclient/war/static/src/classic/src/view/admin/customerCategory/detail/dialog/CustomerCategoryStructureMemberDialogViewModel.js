/**
 * Customer Category Structure Member Dialog ViewModel
 *
 * @author bretislav.kindl
 * @since 18.08.2023
 */
Ext.define('SDBP.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCustomerCategoryStructureMemberDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDBP.i18n',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel'
	],

	stores: {
		parentCustomerCategoryStore: {
			type: 'bcKeyValueStore',
			url: 'admin/customerCategory/readAvailableParentCustomerCategoryList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerCategoryStructureId: '{customerCategoryStructureId}',
					customerCategoryId: '{customerCategoryId}',
					customerCategoryIdList: null, //") List<BCcDataId> aCustomerCategoryIdList,
					transactionId: '{transactionId}'
				}
			}
		},

		customerClusterStore: {
			type: 'bcKeyValueStore',
			url: 'admin/customerCategory/readAvailableCustomerClusterList.json',
			tContext: '{tContext}'
		},

		customerCategoryKpiStore: {
			type: 'bcKeyValueStore',
			url: 'admin/customerCategory/readAvailableCustomerCategoryKpiList.json',
			tContext: '{tContext}'
		},


		// customerCategorySearchStore: {
		// 	type: 'tree',
		// 	proxy: {
		// 		type: 'memory',
		// 		reader: {
		// 			rootProperty: function (data) {
		// 				return data.data || data.childrenList
		// 			}
		// 		}
		// 	},
		// 	fields: [
		// 		{
		// 			name: 'id',
		// 			mapping: SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel.metadata.customerCategoryId.name
		// 		},
		// 		{ name: 'checked', defaultValue: false }]
		//
		// },
	},

	formulas: {
		mbBtnDelete: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'detailData.' + SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.customerCategoryStructureMemberDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		mbBtnEdit: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'detailData.' + SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.customerCategoryStructureMemberModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		dialogTitle: function (get) {
			let title = (get('isCustomerCategoryChannel'))
				? SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.TITLE_CHANNEL
				: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.TITLE_CATEGORY;

			const dialogMode = get('dialogMode');
			if (dialogMode && (dialogMode != BC.utils.BehaviorUtils.modes.view)) {
				title += ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
			}

			return title;
		},
		customerCategoryNameFieldLabel: function (get) {
			return (get('isCustomerCategoryChannel'))
				? SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.channel.field.CUSTOMERCATEGORYNAME
				: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.category.field.CUSTOMERCATEGORYNAME;
		},
		customerCategoryCodeFieldLabel: function (get) {
			return (get('isCustomerCategoryChannel'))
				? SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.channel.field.CUSTOMERCATEGORYCODE
				: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.category.field.CUSTOMERCATEGORYCODE;
		},
		activeFieldLabel: function (get) {
			return (get('isCustomerCategoryChannel'))
				? SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.channel.field.ACTIVE
				: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.category.field.ACTIVE;
		},
		parentCustomerCategoryFieldLabel: function (get) {
			return (get('isCustomerCategoryChannel'))
				? SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.channel.field.PARENTCUSTOMERCATEGORY
				: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.category.field.PARENTCUSTOMERCATEGORY;
		},
	},

	data: {
		/** @type {SDBP.admin.customer.CustomerCategoryStructureMemberDetailOTO | null} */
		detailData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,

	}
});