/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 25.05.2021
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerCareTypeModificationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerCareTypeModificationDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.DateUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerCareTypeModificationDataITOModel'
	],

	openCustomerCareTypeModification: function (customerId, careType) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		vm.set('customerId', customerId);
		vm.set('originalCareType', careType);
		v.show();
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerCareTypeModificationData.json',
				params: { customerId: customerId },
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.customer.CustomerCareTypeModificationDataOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						me.fixDateFields(data);
						vm.set('customerCareTypeData', data);
						vm.set('message', data.message);

						vm.notify();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();


	},

	/**
	 * @private
	 * @param {PSAFS.customer.CustomerCareTypeModificationDataOTO} data
	 */
	fixDateFields: function (data) {
		try {
			if (Ext.isString(data.protocolValidUntil)) {
				data.protocolValidUntil = Ext.Date.parse(data.protocolValidUntil, BC.utils.DateUtils.formats.SERVER)
			}
			if (Ext.isString(data.minimalProtocolValidUntil)) {
				data.minimalProtocolValidUntil = Ext.Date.parse(data.minimalProtocolValidUntil, BC.utils.DateUtils.formats.SERVER)
			}

		} catch (error) {
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onSave: function (component, e) {

		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			params = me.resolveITO();

		view.setLoading(true);

		if (!this.getView().getForm().isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid({ mandantContext: this.getViewModel().get('mandantContext') });
			view.setLoading(false);
			return;
		}

		if (!view.getCustomerAssigmentCmp().doAdditionalValidation()) {
			view.setLoading(false);
			return;
		}

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.caretypemodification.msg.CONFIRMATION,
			function (choice) {
				if (choice === 'yes') {
					BC.utils.RequestUtils
						.ajax({
							url: 'customer/modifyCustomerCareType.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
							tContext: vm.get('tContext'),
							context: {
								mandantContext: vm.get('mandantContext')
							}
						})
						.then(function (result) {
							if (result.success) {
								view.fireEvent('dataChanged');
								view.close();
							}
						})
						.always(view.setLoading.bind(view, false))
						.done();
				} else {
					view.setLoading(false);
				}
			}
		);

	},

	resolveITO: function () {
		const vm = this.getViewModel(),
			v = this.getView(),
			customerAreaAssigmentCmp = v.getCustomerAssigmentCmp(),
			customerAreaAssigmentData = customerAreaAssigmentCmp.getCustomerAssigmentITO(),
			/** @type PSAFS.customer.CustomerCareTypeModificationDataOTO */
			formData = vm.get('customerCareTypeData') || {};


		/** @type PSAFS.customer.CustomerCareTypeModificationDataITO */
		const ito = BC.utils.RecordUtils.getByTOMetadata(formData, PSAFS.modelGen.customer.CustomerCareTypeModificationDataITOModel.metadata);

		ito.customerId = formData.customerId;
		ito.customerAreaAssigment = customerAreaAssigmentData;

		return ito;
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCancel: function (component, e) {
		this.getView().close();
	}

});
