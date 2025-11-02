/**
 * CustomerSelectionDetailTabController
 *
 * @author Sreeraj Rajappan
 * @since 19-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerSelectionDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.LinkUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel',
		'PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel',
		'PSAFS.modelGen.customer.selection.CustomerSelectionMemberBrowseViewOTOModel'
	],

	onRender: function () {
		// Make sure all the required formulae are evaluated first
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			customerSelectionId = vm.get('customerSelectionId'),
			mandantContext = vm.get('mandantContext');

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerSelectionDetail.json',
				params: {
					customerSelectionId: customerSelectionId,
					mandantContext: mandantContext
				},
				tContext: vm.get('tContext'),
				context: {
					mandantContext: mandantContext
				}
			})
			.then(function (result) {
					/**
					 * @type {PSAFS.customer.selection.CustomerSelectionDetailOTO} data
					 */
					var data = result.data;

					if (result.success && data) {

						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

							vm.set('customerSelectionDetail', data);
							vm.set('mandantContext', result.userContext);

							var metaData = PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel.metadata;
							vm.set(metaData.customerSelectionDeletionPermissionLevel.name, data.customerSelectionDeletionPermissionLevel);
							vm.set(metaData.customerSelectionModificationPermissionLevel.name, data.customerSelectionModificationPermissionLevel);

							var cls = result.userContext === 'C' ? 'blueBg' : 'redBg';
							vm.set('biMarkeCls', cls);
							vm.notify();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		var vm = this.getViewModel(),
			metaData = PSAFS.modelGen.customer.selection.CustomerSelectionMemberBrowseViewOTOModel.metadata,
			/** @type {PSAFS.customer.selection.CustomerSelectionMemberBrowseViewOTO} */
			d = data.data;

		vm.set(metaData.addMemberPermissionLevel.name, d.addMemberPermissionLevel);
		vm.set(metaData.addMembersPermissionLevel.name, d.addMembersPermissionLevel);
		vm.set(metaData.removeMemberPermissionLevel.name, d.removeMemberPermissionLevel);
		vm.set(metaData.removeMembersPermissionLevel.name, d.removeMembersPermissionLevel);
		vm.set(metaData.removeAllMembersPermissionLevel.name, d.removeAllMembersPermissionLevel);
	},

	onSelectionNameEdit: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCreateCustomerSelectionDialog();

		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
		dlg.show();
	},

	onDeleteCustomerSelection: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			customerSelectionId = vm.get('customerSelectionId');

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {

				v.setLoading();

				BC.utils.RequestUtils.ajax({
					url: 'customer/deleteCustomerSelection.json',
					tContext: vm.get('tContext'),
					params: {
						customerSelectionId: customerSelectionId,
						mandantContext: vm.get('mandantContext')
					},
					context: {
						mandantContext: vm.get('mandantContext')
					}
				}).then(function (result) {

					if (result.success) {

						if (v.hasListener('datachanged')) {
							v.fireEvent('datachanged');
						}
						v.destroy();
					}
				}).always(v.setLoading.bind(v, false))
					.done();
			}
		}, this);
	},

	onAddCustomerPersonIndividually: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCustomerPersonsDialog();

		vm.set('customerPersonsDialogMode', BC.utils.BehaviorUtils.modes.create);
		dlg.show();
		dlg.getForm().reset();
	},

	removeIndividually: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			customerSelectionMemberId,
			mandantContext = vm.get('mandantContext');

		var selectedData = selectedRecord.getData();
		customerSelectionMemberId = Ext.isObject(selectedData) ? selectedData.customerSelectionMemberId : null;

		Ext.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {

				v.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'customer/removeCustomerSelectionMember.json',
						params: {
							customerSelectionMemberId: customerSelectionMemberId,
							mandantContext: mandantContext
						},
						tContext: vm.get('tContext'),
						context: {
							mandantContext: mandantContext
						}
					})
					.then(function (result) {

							if (result.success) {
								me.onRefresh();
								vm.getStore('gridStore').reload();
							}
						}
					).always(v.setLoading.bind(v, false))
					.done();
			}
		}, this);
	},

	onMarkForSelection: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCustomerSelectionFilteredLookupDialog();

		dlg.isRemoval = false;
		vm.set('filterDialogMode', BC.utils.BehaviorUtils.modes.create);
		dlg.show();
	},

	removeSelection: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCustomerSelectionFilteredLookupDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, PSAFS.i18n.text.news.confirm.msg.DELETENEWS,
			function (choice) {
				if (choice === 'yes') {
					dlg.isRemoval = true;
					vm.set('filterDialogMode', BC.utils.BehaviorUtils.modes.create);
					dlg.show();
				}
			});
	},

	clearAllSelectionMembers: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			customerSelectionId = vm.get('customerSelectionId'),
			mandantContext = vm.get('mandantContext');

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.selection.text.DELETEALLMEMBERSCONFIRM,
			function (button) {
				if (button === 'yes') {
					v.setLoading();

					BC.utils.RequestUtils
						.ajax({
							url: 'customer/removeAllCustomerSelectionMembers.json',
							params: {
								customerSelectionId: customerSelectionId,
								mandantContext: mandantContext
							},
							tContext: vm.get('tContext'),
							context: {
								mandantContext: mandantContext
							}
						})
						.then(function (result) {

								if (result.success) {
									me.onRefresh();
									vm.getStore('gridStore').reload();
								}
							}
						).always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},

	linkRenderer: function (value, opts, record) {

		var v = this.getView(),
			vm = this.getViewModel(),
			mandantContext = vm.get('mandantContext') || BC.userContext,
			/**
			 * @type {PSAFS.customer.CustomerSelectionMemberItemOTO} data
			 */
			data = record.getData(),
			customerId = Ext.isObject(data) ? data.customerId : null;


		return BC.utils.LinkUtils.generateLink(value, function () {

			PSAFS.MainTabPanel.openTab(Ext.apply({
					viewModel: {
						data: {
							customerId: customerId,
							mandantContext: mandantContext
						}
					}
				},
				v.getCustomerDetailTabConfig())
			)
		});
	},

	contactPersonLinkRenderer: function (value, opts, record) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			mandantContext = vm.get('mandantContext') || BC.userContext,
			/**
			 * @type {PSAFS.customer.CustomerSelectionMemberItemOTO} data
			 */
			data = record.getData(),
			customerId = Ext.isObject(data) ? data.customerId : null,
			customerPersonId = Ext.isObject(data) ? data.customerPersonId : null;

		return BC.utils.LinkUtils.generateLink(value, function () {

			PSAFS.MainTabPanel.openTab(Ext.apply({
					viewModel: {
						data: {
							customerId: customerId,
							customerPersonId: customerPersonId,
							defaultActiveTabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerPersonListPermissionLevel.name,
							contactPersonDlgOnShow: true,
							mandantContext: mandantContext
						}
					}
				},
				v.getCustomerDetailTabConfig())
			);
		});
	}
});