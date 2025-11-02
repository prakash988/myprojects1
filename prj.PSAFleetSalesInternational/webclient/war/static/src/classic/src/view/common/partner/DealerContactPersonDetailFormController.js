/**
 * CustomerPersonDetailDialogController
 *
 * @author Sreeraj Rajappan
 * @since 29-01-2018
 */
Ext.define('PSAFS.view.common.partner.DealerContactPersonDetailFormController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsDealerContactPersonDetailFormController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n'
	],

	doSaveProcess: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			params = me.createCustomerPersonDetailITO(),
			mode = vm.get('dialogMode'),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'customer/createCustomerPerson.json' : 'customer/updateCustomerPerson.json';

		BC.utils.RequestUtils
			.ajax({
				url: url,
				method: 'POST',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				var data = result.data;

				if (result.success) {

					if (vm.get('parentMode') !== BC.utils.BehaviorUtils.modes.edit) {
						if (vm.getParent().getParent().getView().hasListener('datachanged')) {
							vm.getParent().getParent().getView().fireEvent('datachanged');
						}
					}

					if (mode === BC.utils.BehaviorUtils.modes.create) {
						vm.set('customerPersonId', data.id);

						me.stopCallback(false);
					} else {
						me.stopCallback(false);
					}

					if (vm.get('parentMode') !== BC.utils.BehaviorUtils.modes.edit) {
						dlg.down('psafsCustomerPersonOtherPersonalDataSubTab').getController().onRefresh();
					}
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	doNewSecretarySaveProcess: function (){
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			params = me.createCustomerPersonDetailITO(),
			url = 'customer/createCustomerPerson.json',
			parentDialogId = vm.get("parentDialogId");

		BC.utils.RequestUtils
			.ajax({
				url: url,
				method: 'POST',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				var data = result.data;
				if (result.success) {
					if(parentDialogId != null && Ext.getCmp(parentDialogId) !== undefined){
						let newSelect = {},
							parentDialog = Ext.getCmp(parentDialogId);
						newSelect.id = data.id;
						newSelect.text = params.firstName + " " + params.lastName;
						parentDialog.getViewModel().set('secretaryComboSelection',newSelect);
						parentDialog.setLoading(false);
					}
					dlg.up('psafsCustomerPersonDetailDialog').hide();
				}else{
					dlg.up('psafsCustomerPersonDetailDialog').setLoading(false);
				}
			})
			.done();
	},

	createCustomerPersonDetailITO: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			mode = vm.get('dialogMode'),
			/**
			 * @type{PSAFS.customer.CustomerPersonDetailOTO}
			 */
			dialogRecord = vm.get('dialogRecord'),
			/**
			 * @type {PSAFS.customer.NewCustomerPersonITO|PSAFS.customer.ChangedCustomerPersonITO| Object} params
			 */
			params = {},
			responsiblePersonList = [],
			psafsCustomerPersonContactConsentSubTab = v.down('psafsCustomerPersonContactConsentSubTab'),
			consentToPersonalDataProcessing = psafsCustomerPersonContactConsentSubTab.lookupViewModel().get('consentToPersonalDataProcessing');

		if (Ext.isEmpty(consentToPersonalDataProcessing)) {
			consentToPersonalDataProcessing = dialogRecord.consentToPersonalDataProcessing;
		}

		(Ext.isEmpty(dialogRecord.email))
			? dialogRecord.emailSupportType = null
			: dialogRecord.noEmailReason = null;

		var store = v.down('psafsCustomerPersonCareSubTab').lookupViewModel().getStore('responsibleUserGridStore'),
			storeItems = store.data.items;

		for (var i = 0; i < storeItems.length; i++) {

			if (Ext.isObject(storeItems[i])) {
				responsiblePersonList.push(storeItems[i].id);
			}
		}

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params.customerId = vm.get('customerId');
		} else {
			params.changeTimestamp = dialogRecord.changeTimestamp;
			params.customerPersonId = dialogRecord.customerPersonId;
		}

		params.email = dialogRecord.email;
		params.isMain = dialogRecord.isMain;
		params.noEmailReason = Ext.isObject(dialogRecord.noEmailReason) ? dialogRecord.noEmailReason.id : dialogRecord.noEmailReason;
		params.birthday = dialogRecord.birthday;
		params.isDriver = dialogRecord.isDriver;
		params.isActive = dialogRecord.isActive;
		params.mobile = dialogRecord.mobile;
		params.privatePhone = dialogRecord.privatePhone;
		params.businessPhone = dialogRecord.businessPhone;
		params.zip = dialogRecord.zip;
		params.city = dialogRecord.city;
		params.streetNumber = dialogRecord.streetNumber;
		params.street = dialogRecord.street;
		params.lastName = dialogRecord.lastName;
		params.firstName = dialogRecord.firstName;
		params.jobName = dialogRecord.jobName;
		params.salutationId = Ext.isObject(dialogRecord.salutation) ? dialogRecord.salutation.id : dialogRecord.salutation;
		params.comment = dialogRecord.comment;
		params.consentToPersonalDataProcessing = consentToPersonalDataProcessing;
		params.customerPersonInterestList = vm.get('customerInterestList');
		params.customerPersonResponsiblePersonList = responsiblePersonList;
		params.emailSupportType = dialogRecord.emailSupportType;
		params.fax = dialogRecord.fax;
		params.title = dialogRecord.title;
		params.secretaryCustomerPersonId = vm.get("secretaryComboSelection.id");
		params['mandantContext'] = vm.get('mandantContext');
		return params;
	},

	insertCustomerAddress: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.customer.CustomerPersonDetailOTO}
			 */
			dialogRecord = vm.get('dialogRecord');

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerInfo.json',
				params: {
					customerId: vm.get('customerId'),
					mandantContext: vm.get('mandantContext')
				},
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.customer.CustomerInfoOTO} data
				 */
				var data = result.data;

				if (result.success && data) {

					dialogRecord.city = data.city;
					dialogRecord.zip = data.zip;
					dialogRecord.street = data.street;
					dialogRecord.streetNumber = data.streetNumber;

					vm.set('dialogRecord', dialogRecord);
					dlg.down('bcFormPanel').setValues(dialogRecord);

					vm.notify();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	doAdditionalValidation: function (formPanel, isFinalValidation, warnings) {
		var me = this,
			vm = me.getViewModel();
		if (Ext.isArray(warnings) && warnings.length > 0 && !isFinalValidation) {
			me.showWarningCallBack(warnings, 0)
		} else {
			if(vm.get('newSecretaryMode')){
				me.doNewSecretarySaveProcess();
			}else{
				me.doSaveProcess();
			}
		}
	},

	showWarningCallBack: function (warnings, nextWarningPointer) {
		var me = this,
			callback = function () {
				me.doSaveProcess();
			};

		if (warnings.length > nextWarningPointer + 1) {
			callback = function () {
				me.showWarningCallBack(warnings, nextWarningPointer + 1);
			}
		}

		var warningMsg = warnings[nextWarningPointer];
		BC.utils.MessageUtils.showMsgBox({
			type: BC.utils.MessageUtils.types.WARNING,
			title: BC.i18n.text.common.dlg.confirm.TITLE,
			msg: warningMsg
		}, callback);
	},

	invalidateCustomerPerson: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			formPanel = v.getForm(),
			mode = vm.get('dialogMode'),
			customerPersonId = vm.get('customerPersonId');

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.person.msg.INVALIDATECUSTOMERPERSON, function (button) {
			if (button === 'yes') {
				if (mode === BC.utils.BehaviorUtils.modes.create) {
					me.stopContinuation(formPanel, null);
					return;
				}
				v.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'customer/invalidateCustomerPerson.json',
						params: {
							customerPersonId: customerPersonId,
							mandantContext: vm.get('mandantContext')
						},
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
						/**
						 * @type {PSAFS.customer.CustomerPersonInvalidationOTO} data
						 */
						var data = result.data;

						if (result.success && data) {
							me.stopContinuation(formPanel, data);
						}
					}).always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},
	/**
	 *
	 * @param formPanel
	 * @param {PSAFS.customer.CustomerPersonInvalidationOTO} data
	 */
	stopContinuation: function (formPanel, data) {
		var me = this,
			vm = me.getViewModel(),
			customerPersonId = vm.get('customerPersonId'),
			mode = vm.get('dialogMode');

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			me.onLoadDialog(customerPersonId, mode);
		} else if (mode === BC.utils.BehaviorUtils.modes.edit) {

			var deleted = data.deleted,
				/** @type {BC.MessageOTO} messageOTO */
				messageOTO = data.messageOTO;

			if (!Ext.isEmpty(messageOTO) && !Ext.isEmpty(messageOTO.text)) {
				BC.utils.MessageUtils.showMsgBox(messageOTO, function () {
					me.stopCallback(deleted);
				});
			} else {
				me.stopCallback(deleted);
			}
		}
	},

	stopCallback: function (deleted) {
		if (deleted === true) {
			this.getView().hide();
		} else {
			this.getView().up('psafsCustomerPersonDetailDialog').getController().onLoadDialog(this.getViewModel().get('customerPersonId'), BC.utils.BehaviorUtils.modes.view);
		}
	},

	onNewSecretary: function (){
		this.getView().up('psafsCustomerPersonDetailDialog').getController().newSecretaryCreationDialog();
	}
});
