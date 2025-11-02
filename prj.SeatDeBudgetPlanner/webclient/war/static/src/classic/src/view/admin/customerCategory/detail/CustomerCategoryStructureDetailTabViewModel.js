/**
 * Customer Category Structure Detail Tab View Model
 *
 * @author bretislav.kindl
 * @since 14.08.2023
 */
Ext.define('SDBP.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCustomerCategoryStructureDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
		'SDBP.i18n',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructureDetailOTOModel',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel'
	],

	stores: {
		treeStore: {
			type: 'tree',
			root: {
				expanded: true
			},
			defaultRootText: SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.treeGrid.text.ROOT,
			proxy: {
				type: 'memory'
			},
			model: 'SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberItemOTOModel'
		},
		structureStateStore: {
			type: 'bcKeyValueStore',
			url: 'admin/customerCategory/readAvailableCustomerCategoryStructureStateList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerCategoryStructureId: '{customerCategoryStructureId}',
					transactionId: '{transactionId}'
				}
			}
		},
	},

	formulas: {
		title: {
			bind: '{detailData}',
			get: function (detailData) {
				let title = SDBP.i18n.text.view.admin.customerCategory.detail.CustomerCategoryStructureDetailTab.TITLE;
				if (detailData && detailData.customerStructureVersion) {
					title += ' - ' + detailData.customerStructureVersion;
				}
				return title;
			}
		},

		contextMenuEditButtonDisabled: {
			bind: {
				contextMenu: '{contextMenuNode}',
				permission: '{detailData.customerCategoryStructureModificationPermissionLevel}',
				tabMode: '{tabMode}'
			},
			get: function (data) {
				if (data && data.tabMode !== BC.utils.BehaviorUtils.modes.view && data.permission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.contextMenu && data.contextMenu.get('customerCategoryStructureMemberModificationPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
					return false;
				}
				return true;
			}
		}
	},

	data: {
		customerCategoryStructureId: null,

		/** @type {SDBP.admin.customer.CustomerCategoryStructureDetailOTO|null} */
		detailData: null,

		tabMode: BC.utils.BehaviorUtils.modes.view,
		sourceCustomerCategoryStructureId: null,
		transactionId: null,

		/** @type {SDBP.admin.customer.CustomerCategoryStructureMemberItemOTO/null} */
		contextMenuNode: null,

		customerCategoryId: null,

		customerCategoryStructureMemberCreationPermissionLevel: null,
		customerCategoryStructureMemberDeletionPermissionLevel: null,
		customerCategoryStructureMemberModificationPermissionLevel: null,


	}
});