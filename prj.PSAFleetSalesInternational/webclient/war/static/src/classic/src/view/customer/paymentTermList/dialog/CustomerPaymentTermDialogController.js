/**
 * Customer Payment Term Dialog Controller
 *
 * @author bretislav.kindl
 * @since 30.03.2023
 */
Ext.define('PSAFS.view.customer.paymentTermList.dialog.CustomerPaymentTermDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerPaymentTermDialogController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.customer.paymentterm.ChangedCustomerPaymentTermITOModel',
		'PSAFS.modelGen.customer.paymentterm.NewCustomerPaymentTermITOModel'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let mode = vm.get('dialogMode'),
			url = mode === BC.utils.BehaviorUtils.modes.create ?
				'paymentTerm/readCustomerPaymentTermDetailForNew.json' : 'paymentTerm/readCustomerPaymentTermDetail.json',
			params = mode === BC.utils.BehaviorUtils.modes.create ?
				{ customerId: vm.get('customerId') } :
				{ customerPaymentTermId: vm.get('customerPaymentTermId') };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type{PSAFS.customer.paymentterm.CustomerPaymentTermDetailOTO} */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('dialogData', data);

					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let mode = vm.get('dialogMode'),
			url = mode === BC.utils.BehaviorUtils.modes.create ?
				'paymentTerm/createCustomerPaymentTerm.json' : 'paymentTerm/modifyCustomerPaymentTerm.json',
			params = mode === BC.utils.BehaviorUtils.modes.create ?
				me.createNewCustomerPaymentTermITOModel() :
				me.createChangedCustomerPaymentTermITOModel();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');
					}
					me.onClose();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	createNewCustomerPaymentTermITOModel: function () {
		const me = this,
			vm = me.getViewModel();

		let itoObject = BC.utils.RecordUtils.getByTOMetadata(vm.get('dialogData'), PSAFS.modelGen.customer.paymentterm.NewCustomerPaymentTermITOModel.metadata);
		itoObject.customerId = vm.get('customerId');

		return itoObject;
	},

	createChangedCustomerPaymentTermITOModel: function () {
		const me = this,
			vm = me.getViewModel();

		let itoObject = BC.utils.RecordUtils.getByTOMetadata(vm.get('dialogData'), PSAFS.modelGen.customer.paymentterm.ChangedCustomerPaymentTermITOModel.metadata);

		return itoObject;
	},

	onClose: function () {
		const v = this.getView();
		v.destroy();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCancel: function (component, e) {
		const me = this,
			vm = me.getViewModel();
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
		me.onRefresh();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onEdit: function (component, e) {
		const me = this,
			vm = me.getViewModel();
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	}

});
