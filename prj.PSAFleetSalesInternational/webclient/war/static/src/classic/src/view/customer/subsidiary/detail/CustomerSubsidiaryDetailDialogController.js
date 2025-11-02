/**
 * CustomerSubsidiaryDetailDialogController
 *
 * @author bretislav.kindl
 * @since 15.03.2021
 */
Ext.define('PSAFS.view.customer.subsidiary.detail.CustomerSubsidiaryDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerSubsidiaryDetailDialogController',

	requires: [
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.subsidiary.ChangedCustomerSubsidiaryITOModel',
		'PSAFS.modelGen.customer.subsidiary.NewCustomerSubsidiaryITOModel'
	],


	uses: [
		'BC.i18n',
		'BC.utils.BehaviorUtils'
	],


	onRefresh: function () {
		const me = this,
			v = this.getView(),
			vm = me.getViewModel(),
			dialogMode = vm.get('dialogMode'),
			url = (dialogMode === BC.utils.BehaviorUtils.modes.create)
				? 'customerSubsidiary/readCustomerSubsidiaryDetailForNew.json'
				: 'customerSubsidiary/readCustomerSubsidiaryDetail.json';

		let params = {};

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			params.customerId = vm.get('customerId');   // customerId is located in a paren VM
		} else {
			params.customerSubsidiaryId = vm.get('customerSubsidiaryId');
		}

		//v.setTitle(PSAFS.i18n.text.customer.field.label.LINKEDPSACUSTOMER + " - " + modeLabel);
		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.customer.subsidiary.CustomerSubsidiaryDetailOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.set('subsidiaryDetail', data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.form.field.Date} field
	 * @param {Date} newValue
	 * @param {Date} oldValue
	 */
	onValidPeriodChange: function (field, newValue, oldValue) {
		if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
			const v = this.getView(),
				subsidiaryCombo = v.lookupReference('subsidiaryCombo');
			subsidiaryCombo.clearValue();
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 * @param {Boolean} reuseCustomerPaymentTerm
	 */
	onSave: function (component, e, reuseCustomerPaymentTerm = null) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dialogMode = vm.get('dialogMode'),
			url = (dialogMode === BC.utils.BehaviorUtils.modes.create)
				? 'customerSubsidiary/createCustomerSubsidiary.json'
				: 'customerSubsidiary/modifyCustomerSubsidiary.json';

		let params;
		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('subsidiaryDetail'), PSAFS.modelGen.customer.subsidiary.NewCustomerSubsidiaryITOModel.metadata);
			params.reuseCustomerPaymentTerm = reuseCustomerPaymentTerm;
		} else {
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('subsidiaryDetail'), PSAFS.modelGen.customer.subsidiary.ChangedCustomerSubsidiaryITOModel.metadata);
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type {PSAFS.customer.subsidiary.CustomerSubsidiaryCreationResultOTO} data
					 */
					const data = result.data;
					if (data) {
						if(data.customerRelationId === null && data.possibleToReuseCustomerPaymentTerm){
							BC.Msg.confirm(
								PSAFS.i18n.text.view.customer.subsidiary.detail.CustomerSubsidiaryDetailDialog.possibleToReuseCustomerPaymentTerm.dialog.TITLE,
								PSAFS.i18n.text.view.customer.subsidiary.detail.CustomerSubsidiaryDetailDialog.possibleToReuseCustomerPaymentTerm.dialog.TEXT,
								function (button) {
									if (button === 'yes') {
										me.onSave(component, e, true);
									}else{
										me.onSave(component, e, false);
									}
								});
							return;
						}else{
							vm.set('customerSubsidiaryId', data.customerRelationId);
						}
					}
					v.fireEvent('refresh');
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onEdit: function (component, e) {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},


	onCancel: function () {
		const me = this,
			v = this.getView();
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
		me.onRefresh();
	},

	onCloseDialog: function () {
		this.getView().destroy();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onDelete: function (component, e) {
		const me = this,
			vm = this.getViewModel(),
			v = this.getView();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				v.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'customerSubsidiary/deleteCustomerSubsidiary.json',
						params: {
							customerSubsidiaryId: vm.get('subsidiaryDetail.customerRelationId'),
							changeTimestamp: vm.get('subsidiaryDetail.changeTimestamp'),
						}
					})
					.then(function (result) {
						if (result.success) {
							v.fireEvent('refresh');
							me.onCloseDialog();
						}
					}).always(v.setLoading.bind(v, false))
					.done();
			}
		});
	}


});