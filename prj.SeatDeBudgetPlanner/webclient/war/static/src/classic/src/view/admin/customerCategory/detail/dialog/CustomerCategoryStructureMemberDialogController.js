/**
 * Customer Category Structure Member Dialog Controller
 *
 * @author bretislav.kindl
 * @since 18.08.2023
 */
Ext.define('SDBP.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdbpCustomerCategoryStructureMemberDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils'
	],

	uses: [
		'BC.utils.RecordUtils',
		'SDBP.modelGen.admin.customer.ChangedCustomerCategoryStructureMemberITOModel',
		'SDBP.modelGen.admin.customer.NewCustomerCategoryStructureMemberITOModel'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			isCreate = vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create,
			url = (isCreate) ?
				'admin/customerCategory/readCustomerCategoryStructureMemberDetailForNew.json' :
				'admin/customerCategory/readCustomerCategoryStructureMemberDetail.json',
			params = (isCreate)
				? {
					customerCategoryStructureId: vm.get('customerCategoryStructureId'), // located in the parent VM
					isCustomerCategoryChannel: vm.get('isCustomerCategoryChannel'),
					parentCustomerCategoryId: vm.get('parentCustomerCategoryId'),
					transactionId: vm.get('transactionId')  // located in the parent VM
				}
				: {
					customerCategoryStructureId: vm.get('customerCategoryStructureId'), // located in the parent VM
					customerCategoryId: vm.get('detailData.customerCategoryId'),
					transactionId: vm.get('transactionId')  // located in the parent VM
				};
		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.admin.customer.CustomerCategoryStructureMemberDetailOTO} */
				const data = result.data;
				if (result.success && data) {
					data.channel = vm.get('isCustomerCategoryChannel');
					vm.set('detailData', data);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onCloseDialog: function () {
		this.getView().destroy();
	},

	onEditCancel: function () {
		let me = this,
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.onRefresh();
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
				}
			}
		);
	},

	onEdit: function () {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onSave: function () {
		const me = this,
			v = me.getView();

		if (!v.getForm().isValid()) {
			return;
		}

		const vm = me.getViewModel(),
			isCreate = (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create),
			detailData = vm.get('detailData'),
			url = (isCreate)
				? 'admin/customerCategory/createCustomerCategoryStructureMember.json'
				: 'admin/customerCategory/modifyCustomerCategoryStructureMember.json';
		const
			/** @type {SDBP.admin.customer.ChangedCustomerCategoryStructureMemberITO | SDBP.admin.customer.NewCustomerCategoryStructureMemberITO} */
			params = (isCreate)
				? BC.utils.RecordUtils.getByTOMetadata(detailData, SDBP.modelGen.admin.customer.NewCustomerCategoryStructureMemberITOModel.metadata)
				: BC.utils.RecordUtils.getByTOMetadata(detailData, SDBP.modelGen.admin.customer.ChangedCustomerCategoryStructureMemberITOModel.metadata);

		params.customerCategoryStructureId = vm.get('customerCategoryStructureId'); // located in the parent VM
		params.transactionId = vm.get('transactionId');  // located in the parent VM

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					/** @type {SDBP.admin.customer.CustomerCategoryStructureMemberModificationResultOTO} */
					const data = result.data;

					vm.set('detailData.customerCategoryId', data.customerCategoryId);
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);

					me.onRefresh();

					v.fireEvent('memberModificationResult', data);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onDelete: function () {
		let me = this,
			v = me.getView(),
			vm = this.getViewModel(),
			params = {
				customerCategoryStructureId: vm.get('customerCategoryStructureId'),
				customerCategoryId: vm.get('detailData.customerCategoryId'),
				transactionId: vm.get('transactionId')
			};

		Ext.MessageBox.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (btn) {
			if (btn === 'yes') {
				v.setLoading(true);

				BC.utils.RequestUtils
					.ajax({
						url: 'admin/customerCategory/deleteCustomerCategoryStructureMember.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},
});