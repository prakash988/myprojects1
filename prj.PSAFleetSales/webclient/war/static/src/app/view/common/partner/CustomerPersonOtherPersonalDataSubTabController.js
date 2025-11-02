/**
 * CustomerPersonOtherPersonalDataSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 31-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonOtherPersonalDataSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerPersonOtherPersonalDataSubTabController',

	requires: [
		'BC.modelGen.LocalizedEnumOTOModel',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel'
	],

	onSubTabActivate: function () {
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			consentRadioGroupContainer = v.lookupReference('consentRadioGroupContainer'),
			/**
			 * @type {PSAFS.customer.CustomerPersonDetailOTO} dialogRecord
			 */
			dialogRecord = vm.get('dialogRecord'),
			radioItems = [],
			mode = vm.get('dialogMode'),
			stopModeBehavior = null;

		var availableConsentToPersonalDataProcessingTypeList = dialogRecord.availableConsentToPersonalDataProcessingTypeList,
			len = Ext.isArray(availableConsentToPersonalDataProcessingTypeList) ? availableConsentToPersonalDataProcessingTypeList.length : 0,
			consentToPersonalDataProcessingTypeId = Ext.isObject(dialogRecord.consentToPersonalDataProcessingType) ?
				dialogRecord.consentToPersonalDataProcessingType.id : dialogRecord.consentToPersonalDataProcessingType;

		for (var i = 0; i < len; i++) {

			var margin = i === 0 ? '0' : '0 0 0 30';
			var radioItem = {
				boxLabel: availableConsentToPersonalDataProcessingTypeList[i].text,
				inputValue: availableConsentToPersonalDataProcessingTypeList[i].id,
				margin: margin,
				checked: consentToPersonalDataProcessingTypeId === availableConsentToPersonalDataProcessingTypeList[i].id
			};

			radioItems.push(radioItem);
		}

		var rGroup = {
			xtype: 'bcRadioGroup',
			dataPropertyName: BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
			metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.consentToPersonalDataProcessingType,
			columns: 3,
			bodyPadding: 10,
			margin: '5 0 0 0',
			defaults: {
				defaultBindProperty: null,
				height: 18
			},
			bind: {
				behavior: '{consentViewBehavior}'
			},
			listeners: {
				change: 'onConsentTypeChange'
			},
			items: radioItems
		};

		consentRadioGroupContainer.removeAll();
		consentRadioGroupContainer.add(rGroup);

		if (consentToPersonalDataProcessingTypeId === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.UNKNOWN.name) {
			vm.set('consentMessageModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly);
		}
		else {
			vm.set('consentMessageModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
		}

		if (Ext.isEmpty(dialogRecord.email)) {
			vm.set('noEmailReasonModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
		}
		else {
			if (consentToPersonalDataProcessingTypeId === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.GIVEN.name) {
				vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			}
			else {
				vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			}
			vm.set('noEmailReasonModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
		}

		if (dialogRecord.isActive && dialogRecord.isMain) {
			vm.set('isActiveModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			vm.set('isMainModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		}
		else {
			vm.set('isActiveModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			vm.set('isMainModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
		}
		if (mode === BC.utils.BehaviorUtils.modes.create || consentToPersonalDataProcessingTypeId === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.UNKNOWN.name) {
			stopModeBehavior = BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
		}
		else {
			stopModeBehavior = BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		}

		vm.set('stopModeBehavior', stopModeBehavior);
		vm.set('emailOriginalValue', dialogRecord.email);
		vm.getStore('emailSupportTypeStore').loadRawData(dialogRecord.availableEmailSupportTypeList);
		vm.notify();
	},

	onIsActiveChange: function (c, newValue) {
		var me = this,
			vm = me.getViewModel();

		if (newValue && !vm.get('dialogRecord.isMain')) {
			vm.set('isMainModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
		}
		else {
			vm.set('dialogRecord.' + PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.isMain.name, newValue);
			vm.set('isMainModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		}
		vm.notify();
	},

	onConsentTypeChange: function (c, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerPersonDetailOTO} dialogRecord
			 */
			dialogRecord = vm.get('dialogRecord'),
			originalConsentType = Ext.isObject(dialogRecord) ? dialogRecord.consentToPersonalDataProcessingType : null,
			originalConsent = Ext.isObject(originalConsentType) ? originalConsentType.id : originalConsentType,
			consentType = Ext.isObject(newVal) ? newVal.id : newVal,
			CustomerPersonDetailOTO = PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata,
			ConsentToPersonalDataProcessingOTO = PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata,
			consentCheckBoxContainer = v.up('psafsDealerContactPersonDetailForm').down('psafsCustomerPersonContactConsentSubTab').lookupReference('consentCheckBoxContainer'),
			checkBoxItems = consentCheckBoxContainer.items.items;

		if (consentType === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.GIVEN.name) {

			if (originalConsent === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.UNKNOWN.name) {

				vm.set('stopModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
				vm.set('dialogRecord.' + CustomerPersonDetailOTO.consentToPersonalDataProcessing.name + '.' + ConsentToPersonalDataProcessingOTO.isPhoneNotAllowed.name, false);
				vm.set('dialogRecord.' + CustomerPersonDetailOTO.consentToPersonalDataProcessing.name + '.' + ConsentToPersonalDataProcessingOTO.isEmailNotAllowed.name, false);
				vm.set('dialogRecord.' + CustomerPersonDetailOTO.consentToPersonalDataProcessing.name + '.' + ConsentToPersonalDataProcessingOTO.isMobileNotAllowed.name, false);
				vm.set('dialogRecord.' + CustomerPersonDetailOTO.consentToPersonalDataProcessing.name + '.' + ConsentToPersonalDataProcessingOTO.isPostNotAllowed.name, false);
			}

			for (var i = 0; i < 4; i++) {
				checkBoxItems[i].suspendEvents(false); // Stop all events.

				// Why is it here
				// checkBoxItems[i].setValue(false);
				checkBoxItems[i].resumeEvents();
			}

			if (!Ext.isEmpty(dialogRecord.email)) {
				vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			}
			me.resolveEmailOptIn(true, true, newVal);
		}
		else if (consentType === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.UNKNOWN.name) {

			vm.set('stopModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			vm.set('dialogRecord.' + CustomerPersonDetailOTO.consentToPersonalDataProcessing.name + '.' + ConsentToPersonalDataProcessingOTO.isPhoneNotAllowed.name, true);
			vm.set('dialogRecord.' + CustomerPersonDetailOTO.consentToPersonalDataProcessing.name + '.' + ConsentToPersonalDataProcessingOTO.isEmailNotAllowed.name, true);
			vm.set('dialogRecord.' + CustomerPersonDetailOTO.consentToPersonalDataProcessing.name + '.' + ConsentToPersonalDataProcessingOTO.isMobileNotAllowed.name, true);
			vm.set('dialogRecord.' + CustomerPersonDetailOTO.consentToPersonalDataProcessing.name + '.' + ConsentToPersonalDataProcessingOTO.isPostNotAllowed.name, true);

			for (var j = 0; j < 4; j++) {
				checkBoxItems[j].suspendEvents(false); // Stop all events.

				// Why is this here
				// checkBoxItems[j].setValue(true); // invert value
				checkBoxItems[j].resumeEvents();
			}

			me.resolveEmailOptIn(false, false, newVal);
			if (!Ext.isEmpty(dialogRecord.email)) {
				vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			}
		}
		else if (consentType === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.WITHDRAWN.name) {

			me.resolveEmailOptIn(false, false, newVal);
			if (!Ext.isEmpty(dialogRecord.email)) {
				vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			}
		}

		vm.notify();
	},

	resolveEmailOptIn: function (consentGiven, consentJustGiven, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			noEmailReasonCmp = v.lookupReference('noEmailReasonCmp'),
			emailSupportTypeCmp = v.lookupReference('emailSupportTypeCmp'),
			/**
			 * @type {PSAFS.customer.CustomerPersonDetailOTO} dialogRecord
			 */
			dialogRecord = vm.get('dialogRecord'),
			email = dialogRecord.email,
			emailOriginalValue = vm.get('emailOriginalValue'),
			emailSupportTypeList = dialogRecord.availableEmailSupportTypeList;

		if (Ext.isEmpty(email)) {

			vm.set('noEmailReasonModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
		}
		else {
			vm.set('noEmailReasonModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
			vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);

			if ((emailOriginalValue !== newVal && consentGiven !== false) || consentJustGiven === true) {

				emailSupportTypeCmp.setValue(emailSupportTypeList[1]);
			}
			else if (consentGiven === false) {
				emailSupportTypeCmp.setValue(emailSupportTypeList[0]);
				vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			}
		}

		noEmailReasonCmp.validate();
		emailSupportTypeCmp.validate();
	},

	onEmailChange: function (c, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			emailSupportTypeCmp = v.lookupReference('emailSupportTypeCmp'),
			/**
			 * @type {PSAFS.customer.CustomerPersonDetailOTO} dialogRecord
			 */
			dialogRecord = vm.get('dialogRecord'),
			originalConsentType = Ext.isObject(dialogRecord) ? dialogRecord.consentToPersonalDataProcessingType : null,
			consent = Ext.isObject(originalConsentType) ? originalConsentType.id : originalConsentType,
			emailSupportTypeList = dialogRecord.availableEmailSupportTypeList;

		if (c.isValid() && !Ext.isEmpty(newVal)) {
			if (consent === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.GIVEN.name) {
				vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);

				emailSupportTypeCmp.setValue(emailSupportTypeList[1]);
			}
			else {
				vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);

				emailSupportTypeCmp.setValue(emailSupportTypeList[0]);

			}
			vm.set('noEmailReasonModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
		}
		else {
			vm.set('noEmailReasonModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			vm.set('emailSupportTypeModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
		}
	}
});