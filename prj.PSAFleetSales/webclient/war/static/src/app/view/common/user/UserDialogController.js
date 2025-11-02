/**
 * UserDialogController
 *
 * @author Sreeraj Rajappan
 * @since 22-12-2017
 */
Ext.define('PSAFS.view.common.user.UserDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsUserDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerUserDetailOTOModel'
	],

	onRefresh: function () {
		var vm = this.getViewModel();
		vm.getParent().getView().getController().onRefresh();
	},

	onLoadUserDialogData: function (customerId, customerUserId, mode) {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			dlgMode = mode || vm.get('dialogMode'),
			modeLabel = dlgMode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL :
				dlgMode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL,
			url = dlgMode === BC.utils.BehaviorUtils.modes.create ?
				'customer/readNewCustomerUserDetail.json' : 'customer/readCustomerUserDetail.json',
			params = {};

		dlg.show();
		dlg.setLoading(true);

		if (dlgMode === BC.utils.BehaviorUtils.modes.create) {
			params.customerId = customerId;
		}
		else {
			params.customerUserId = customerUserId;
		}
		params.userContext = BC.userContext;
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.customer.CustomerUserDetailOTO}
				 */
				var data = result.data;

				if (result.success && data) {

					var userRole = Ext.isObject(data.userRole) ? data.userRole.text : data.userRole;
					dlg.setTitle(userRole + " - " + modeLabel);

					vm.set('dialogRecord', data);
					vm.set('customerUserId', data.customerUserId);
					var customerUserModificationPermissionName = PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.customerUserModificationPermissionLevel.name,
						customerUserDeletionPermissionName = PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.customerUserDeletionPermissionLevel.name,
						customerUserPasswordSendingPermissionName = PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.customerUserPasswordSendingPermissionLevel.name;

					vm.set(customerUserModificationPermissionName, data.customerUserModificationPermissionLevel);
					vm.set(customerUserDeletionPermissionName, data.customerUserDeletionPermissionLevel);
					vm.set(customerUserPasswordSendingPermissionName, data.customerUserPasswordSendingPermissionLevel);

					if (dlgMode === BC.utils.BehaviorUtils.modes.create) {
						var infoForNewCustomerUser = Ext.String.format(PSAFS.i18n.text.customer.user.text.CUSTOMERUSERINFO,
							Ext.isObject(data.userRole) ? data.userRole.text : data.userRole, data.currentCustomerUserCount,
							data.maximalCustomerUserCount);


						vm.set('infoForNewCustomerUser', infoForNewCustomerUser);
						vm.set('dialogMode', dlgMode);
					}
					else {
						vm.set('infoForNewCustomerUser', null);
						vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					}

					// Synchronously evaluate the permission formulae before mode binding
					vm.notify();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onUserDialogEdit: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			dialogData = vm.get('dialogRecord'),
			userRole = Ext.isObject(dialogData.userRole) ? dialogData.userRole.text : dialogData.userRole;

		dlg.setTitle(userRole + " - " + BC.i18n.text.common.btn.edit.LABEL);
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	isFormValid: function (form) {
		var isValid = true,
			fields = form.getForm().getFields();

		fields.each(function (field) {
			if (!field.isHidden || (field.isHidden && !field.isHidden())) {
				isValid = isValid && field.isValid();
			}
		});

		return isValid;
	},

	onUserDialogSave: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			form = dlg.getForm(),
			dlgMode = vm.get('dialogMode'),
			url = dlgMode === BC.utils.BehaviorUtils.modes.create ?
				'customer/createCustomerUser.json' : 'customer/modifyCustomerUser.json',
			/**
			 * @type{PSAFS.customer.CustomerUserDetailOTO}
			 */
			dialogData = vm.get('dialogRecord');

		if (!me.isFormValid(form)) {
			BC.utils.MessageUtils.showFormIsInvalid({mandantContext: this.getViewModel().get('mandantContext')});
			return;
		}

		dlg.setLoading(true);

		var params = me.createUserDialogRequestParams(dlgMode);
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					var customerUserId = dlgMode === BC.utils.BehaviorUtils.modes.create ? result.data.id : dialogData.customerUserId;

					vm.set('customerUserId', customerUserId);
					me.onLoadUserDialogData(null, customerUserId, BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
				else {
					BC.utils.MessageUtils.showRequestResult(result, {mandantContext: me.getViewModel().get('mandantContext')});
				}

			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	createUserDialogRequestParams: function (mode) {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.customer.ChangedCustomerUserITO/PSAFS.customer.NewCustomerUserITO} params
			 */
			params = {},
			/**
			 * @type {PSAFS.customer.CustomerUserDetailOTO} dialogData
			 */
			dialogData = vm.get('dialogRecord');

		params.businessPhone = dialogData.businessPhone;
		params.city = dialogData.city;
		params.email = dialogData.email;
		params.fax = dialogData.fax;
		params.firstName = dialogData.firstName;
		params.isActive = !!dialogData.isActive;
		params.jobName = dialogData.jobName;
		params.lastName = dialogData.lastName;
		params.salutationId = Ext.isObject(dialogData.salutation) ? dialogData.salutation.id : dialogData.salutation;
		params.street = dialogData.street;
		params.streetNumber = dialogData.streetNumber;
		params.zip = dialogData.zip;

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params.customerId = vm.get('customerId');
		}
		else {
			params.changeTimestamp = dialogData.changeTimestamp;
			params.customerUserId = dialogData.customerUserId || vm.get('customerUserId');
		}

		return params;
	},

	onUserDialogCancel: function () {
		var me = this,
			vm = me.getViewModel(),
			dialogMode = vm.get('dialogMode');

		if(dialogMode === BC.utils.BehaviorUtils.modes.create){
			this.onUserDialogClose();
		}
		else{
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.onLoadUserDialogData(null, vm.get('customerUserId'), BC.utils.BehaviorUtils.modes.view);
					}
				}, {
					mandantContext: vm.get('mandantContext')
				}
			);
		}
	},

	onUserDialogItemDelete: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			params = {},
			/**
			 * @type{PSAFS.customer.CustomerUserDetailOTO}
			 */
			dialogData = vm.get('dialogRecord'),
			customerUserId = dialogData.customerUserId;

		dlg.show();

		params.customerUserId = customerUserId;
		params.userContext = BC.userContext;

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {

				dlg.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'customer/deleteCustomerUser.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
						if (result.success) {
							me.onUserDialogClose();
							me.onRefresh();
						}
						dlg.setLoading(false);
					}).always(dlg.setLoading.bind(dlg, false))
					.done();
			}
		});
	},

	onUserPasswordSend: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			params = {},
			/**
			 * @type{PSAFS.customer.CustomerUserDetailOTO}
			 */
			dialogData = vm.get('dialogRecord'),
			customerUserId = dialogData.customerUserId;

		dlg.setLoading(true);
		dlg.show();

		params.customerUserId = customerUserId;
		params.userContext = BC.userContext;
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/sendCustomerUserPassword.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {

				if (result.success) {
					BC.utils.MessageUtils.showMsgBox(
						{
							title: BC.i18n.text.common.dlg.info.TITLE,
							type: BC.utils.MessageUtils.types.INFO,
							buttons: Ext.Msg.OK,
							msg: PSAFS.i18n.text.customer.user.msg.PASSWORD_SENT,
							context: {mandantContext: vm.get('mandantContext')}
						},
						function (button) {
							if (button === 'ok') {
								me.onLoadUserDialogData(null, customerUserId, BC.utils.BehaviorUtils.modes.view);
							}
						}
					);
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onUserDialogClose: function () {
		this.getView().hide();
	}
});