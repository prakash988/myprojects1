/**
 * Financial Approval Email Notification - Dialog - Controller
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsFinancialApprovalEmailNotificationDialogController',

	requires: [
		'PSAFS.i18n'
	],

	uses: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.admin.finance.notification.ChangedFinancialApprovalEmailNotificationITOModel',
		'PSAFS.modelGen.admin.finance.notification.NewFinancialApprovalEmailNotificationITOModel'
	],

	onRefresh: function () {
		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = this.getViewModel(),
			url = (this.isCreate(vm))
				? 'admin/financialApproval/emailNotification/readEmailNotificationDetailForNew.json'
				: 'admin/financialApproval/emailNotification/readEmailNotificationDetail.json',
			params = (this.isCreate(vm))
				? {}
				: { emailNotificationId: vm.get('emailNotificationId') };


		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.admin.finance.document.FinancialApprovalEmailNotificationDetailOTO} */
				const data = result.data;
				const cAuthorizationRuleType = PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants;

				if (result.success === true && data) {
					vm.set('emailNotificationDetail', data);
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

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCancelEdit: function (component, e) {
		if (this.getViewModel().get('dialogMode') === BC.utils.BehaviorUtils.modes.edit) {
			this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
			this.onRefresh();
		} else {
			this.getView().destroy();
		}
	},

	onSave: function () {
		const v = this.getView();

		v.setLoading(true);

		if (!v.getForm().isValid()) {
			v.setLoading(false);
			return;
		}

		const vm = this.getViewModel(),
			url = (this.isCreate(vm))
				? 'admin/financialApproval/emailNotification/createEmailNotification.json'
				: 'admin/financialApproval/emailNotification/modifyEmailNotification.json',
			params = (this.isCreate(vm))
				? this.createNewFinancialApprovalEmailNotificationITO(vm)
				: this.createChangedFinancialApprovalEmailNotificationITO(vm);

		params.forceUpdate = false;

		this.doSave(url, params);

	},

	doSave: function (url, params) {
		const v = this.getView(),
			vm = this.getViewModel(),
			me = this;

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const data = result.data;

				if (result.success === true) {
					if (me.isCreate(vm)) {
						vm.set('emailNotificationId', data.id);
					}
					v.fireEvent('datachanged');
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}

			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @returns {boolean}
	 */
	isCreate: function (vm) {
		return (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create);
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.admin.finance.notification.NewFinancialApprovalEmailNotificationITO}
	 */
	createNewFinancialApprovalEmailNotificationITO: function (vm) {
		/** @type {PSAFS.admin.finance.notification.NewFinancialApprovalEmailNotificationITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('emailNotificationDetail'), PSAFS.modelGen.admin.finance.notification.NewFinancialApprovalEmailNotificationITOModel.metadata);
		return r;
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.admin.finance.notification.ChangedFinancialApprovalEmailNotificationITO}
	 */
	createChangedFinancialApprovalEmailNotificationITO: function (vm) {
		/** @type {PSAFS.admin.finance.notification.ChangedFinancialApprovalEmailNotificationITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('emailNotificationDetail'), PSAFS.modelGen.admin.finance.notification.ChangedFinancialApprovalEmailNotificationITOModel.metadata);
		return r;
	},


	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onDelete: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.Msg.confirm(
			BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.common.msg.DELETE_ITEM_CONFIRMATION,
			function (button) {
				if (button === 'yes') {

					v.setLoading();

					const params = {
						emailNotificationId: vm.get('emailNotificationId'),
						changeTimestamp: vm.get('emailNotificationDetail.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'admin/financialApproval/emailNotification/deleteEmailNotification.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
						})
						.then(function (result) {
							if (result.success) {
								v.fireEvent('datachanged');
								v.destroy();
							}
						})
						.always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onMarketSelect: function (combo, record) {
		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			const vm = this.getViewModel();
			if (BC.utils.RecordUtils.idOf(vm.get('emailNotificationDetail.mandant'))) {
				vm.set('emailNotificationDetail.mandant', null);
			}
		}
	}


});