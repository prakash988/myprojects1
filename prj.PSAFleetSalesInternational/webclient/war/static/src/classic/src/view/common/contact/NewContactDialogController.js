/**
 * NewContactDialogController
 *
 * @author Sreeraj Rajappan
 * @since 16-10-2018
 */
Ext.define('PSAFS.view.common.contact.NewContactDialogController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsNewContactDialogController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.contact.NewContactForModificationOTOModel'
	],

	onTargetTypeChange: function (c, newVal) {
		var vm = this.getViewModel(),
			v = this.getView(),
			val = Ext.isObject(newVal) ? newVal.id : newVal,
			contactCategoryCombo = v.lookupReference('contactCategoryCombo');

		vm.set('contactTargetType', Ext.isObject(newVal) ? newVal.id : newVal);

		contactCategoryCombo.reset();
		contactCategoryCombo.lastQuery = null;
		contactCategoryCombo.validate();

		if(val === PSAFS.EnumMetadata.system.UserRole.constants.DEALER.name) {
			vm.set('dealerComboHidden', false);
			vm.set('customerId', null);
			if(Ext.isEmpty(vm.get('dialogRecord').dealer)) {
				vm.set('responsibleUserDisabled', true);
				vm.set('customerCategoryDisabled', true);
			} else {
				vm.set('dealerId', vm.get('dialogRecord').dealer);
				vm.set('responsibleUserDisabled', false);
				vm.set('customerCategoryDisabled', false);
			}
		}

		if(val === PSAFS.EnumMetadata.system.UserRole.constants.CUSTOMER.name) {
			vm.set('dealerComboHidden', true);
			vm.set('dealerId', null);
			if(Ext.isEmpty(vm.get('dialogRecord').customer)) {
				vm.set('responsibleUserDisabled', true);
				vm.set('customerCategoryDisabled', true);
			} else {
				vm.set('customerId', vm.get('dialogRecord').customer);
				vm.set('responsibleUserDisabled', false);
				vm.set('customerCategoryDisabled', false);
			}
		}

		vm.notify();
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

	onContactDialogSave: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView(),
			v = dlg.parentView,
			form = dlg.getForm(),
			url = 'contact/createContact.json';

		if (!me.isFormValid(form)) {
			BC.utils.MessageUtils.showFormIsInvalid({ mandantContext: vm.get('mandantContext') });
			return;
		}

		dlg.setLoading();

		var params = me.createContactCreationRequestParams();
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
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');
					}

					var data = result.data,
						contactId = data.id;

					me.onOpenContactDetailTab(BC.utils.BehaviorUtils.modes.create, contactId);
					v.getController().onRefresh();
				}
				else {
					BC.utils.MessageUtils.showRequestResult(result, { mandantContext: vm.get('mandantContext') });
				}
				dlg.hide();

			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	createContactCreationRequestParams: function () {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.contact.NewContactITO} params
			 */
			params = {},
			/**
			 * @type {PSAFS.contact.NewContactForModificationOTO} dialogData
			 */
			dialogData = vm.get('dialogRecord');

		params.dealerId = vm.get('dealerId');
		params.customerId = vm.get('customerId');
		params.contactStartDate = dialogData.contactStartDate;
		params.contactEndDate = dialogData.contactEndDate;
		params.contactState = dialogData.contactState;
		params.contactType = dialogData.contactType;
		params.contactCategoryId = Ext.isObject(dialogData.contactCategory) ? dialogData.contactCategory.id : dialogData.contactCategory;
		params.responsibleUserId = Ext.isObject(dialogData.responsibleUser) ? dialogData.responsibleUser.id : dialogData.responsibleUser;

		return params;
	},

	onOpenContactDetailTab: function (mode, contactId) {
		var v = this.getView(),
			vm = this.getViewModel();

		PSAFS.MainTabPanel.openTab(Ext.apply({
				viewModel: {
					data: {
						dataId: contactId,
						contactDetailTabMode: mode,
						mandantContext: vm.get('mandantContext')
					}
				}
			},
			v.getContactDetailTabConfig())
		);
	},

	onContactDialogClose: function () {
		var dlg = this.getView();

		dlg.getForm().reset();
		dlg.hide();
	},

	onContactTypeToggle: function (c) {
		var vm = this.getViewModel();
		vm.set('dialogRecord.' + PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactType.name, c.contactType.name);
	},

	onContactStateChange: function (c, newVal) {
		var v = this.getView(),
			contactEndTimeField = v.lookupReference('contactEndTimeField');

		newVal === PSAFS.EnumMetadata.contact.ContactState.constants.CLOSED.name ?
			contactEndTimeField.allowBlank = false : contactEndTimeField.allowBlank = true;

		contactEndTimeField.validate();
	},

	onStartDateTimeChange: function (c, newVal) {
		var v = this.getView(),
			vm = this.getViewModel(),
			startDate = vm.get('dialogRecord.' + PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactStartDate.name);

		if (typeof startDate === "string") {
			var dateArray = startDate.split(' '),
				dateProps = dateArray[0].split('.');

			startDate = new Date(dateProps[2], dateProps[1] - 1, dateProps[0]);
		}

		if (newVal && startDate) {
			startDate.setHours(newVal.getHours());
			startDate.setMinutes(newVal.getMinutes());
			startDate.setSeconds(newVal.getSeconds());
		}
		if (v.lookupReference('contactEndTimeField').getValue() && startDate > v.lookupReference('contactEndTimeField').getValue()) {
			v.lookupReference('contactEndTimeField').setValidation(false);
			v.lookupReference('contactEndTimeField').markInvalid(true);
		}
		vm.set('startTime', new Date(startDate));
		vm.set('dialogRecord.' + PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactStartDate.name, new Date(startDate));
	},

	onEndDateTimeChange: function (c, newVal) {
		var vm = this.getViewModel(),
			endDate = vm.get('dialogRecord.' + PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactStartDate.name);

		if (typeof endDate === "string") {
			var dateArray = endDate.split(' '),
				dateProps = dateArray[0].split('.');

			endDate = new Date(dateProps[2], dateProps[1] - 1, dateProps[0]);
		}

		if (newVal && endDate) {
			newVal.setFullYear(endDate.getFullYear());
			newVal.setMonth(endDate.getMonth());
			newVal.setDate(endDate.getDate());
		}

		vm.set('dialogRecord.' + PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactEndDate.name, new Date(newVal));
		vm.notify();
	},

	onDealerChange: function(thisEl, newValue, oldValue) {
    	let me = this,
			vm = me.getView().getViewModel();

		if(!Ext.isEmpty(newValue)){
			vm.set('responsibleUserDisabled', false);
			vm.set('customerCategoryDisabled', false);
			vm.set('dealerId', newValue);
		} else {
			vm.set('responsibleUserDisabled', true);
			vm.set('customerCategoryDisabled', false);
			vm.set('dealerId', null);
		}
	},

	onCustomerChange: function(thisEl, newValue, oldValue) {
		let me = this,
			vm = me.getView().getViewModel();

		if(!Ext.isEmpty(newValue)){
			vm.set('responsibleUserDisabled', false);
			vm.set('customerCategoryDisabled', false);
			vm.set('customerId', newValue);
		} else {
			vm.set('responsibleUserDisabled', true);
			vm.set('customerCategoryDisabled', true);
			vm.set('customerId', null);
		}
	}
});