/**
 * Customer Care Form Controller
 *
 * @author adam.dressler
 * @since 24.01.2018
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerCareFormController', {
	extend: 'BC.view.panel.TabController',

	alias: 'controller.psafsCustomerCareFormController',

	requires: [
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.customer.ChangedCustomerCareDataITOModel'
	],


	createCustomerCareITO: function () {

		const vm = this.getViewModel(),
			v = this.getView(),
			customerAreaAssigmentCmp = v.getCustomerAssigmentCmp(),
			customerAreaAssigmentData = customerAreaAssigmentCmp.getCustomerAssigmentITO(),
			/** @type PSAFS.customer.CustomerCareDataOTO */
			formData = vm.get('customerCareData') || {};


		if (!this.getView().getForm().isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid({ mandantContext: this.getViewModel().get('mandantContext') });
			PSAFS.MainTabPanel.getActiveTab().setLoading(false);
			return;
		}

		if (!this.doAdditionalValidation()) {
			return;
		}
		/** @type PSAFS.customer.ChangedCustomerCareDataITO */
		const ito = BC.utils.RecordUtils.getByTOMetadata(formData, PSAFS.modelGen.customer.ChangedCustomerCareDataITOModel.metadata);

		ito.customerId = formData.customerId;
		ito.customerAreaAssigment = customerAreaAssigmentData;

		if (Ext.isArray(formData.externalIfdbCustomerIdentificationList)){
			for (let i=0; i < formData.externalIfdbCustomerIdentificationList.length; i++){
				const field = v.down('field[mandant='+formData.externalIfdbCustomerIdentificationList[i].mandant.id+']');
				formData.externalIfdbCustomerIdentificationList[i].externalCustomerIdent = field.getValue();
			}
		}

		return ito;
	},

	doAdditionalValidation: function () {
		return this.getView().getCustomerAssigmentCmp().doAdditionalValidation();
	},

	onBranchStoreLoad: function (store) {
		if (Ext.isObject(store.lastOptions.params)) {
			store.filter('text', store.lastOptions.params.likeString);
		}
	},

	/** @param {PSAFS.customer.CustomerCareDataOTO} customerCareData */
	fillIfdbFieldset: function (customerCareData) {
		const me = this,
			v = me.getView(),
			fieldset = v.lookupReference('ifdbSourceIdFieldset');

		fieldset.removeAll();
		fieldset.setPermissionLevel(customerCareData.externalIfdbCustomerIdentificationFieldPermissionLevel);

		const newItemList = [],
			itemModeBehavior = BC.utils.BehaviorUtils.isEnabled(customerCareData.externalIfdbCustomerIdentificationFieldPermissionLevel)
				? BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
				: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll;

		if (customerCareData && customerCareData.externalIfdbCustomerIdentificationList) {
			customerCareData.externalIfdbCustomerIdentificationList.forEach(function (item) {
				newItemList.push({
					xtype: 'bcTextField',
					fieldLabel: item.mandant.text,
					value: item.externalCustomerIdent,
					mandant: item.mandant.id,
					name: 'externalCustomerIdent',
					modeBehavior: itemModeBehavior,
					readonly: (v.mode === BC.utils.BehaviorUtils.modes.view),
					mode: v.mode,
					disabled: true,
					defaultBindProperty: null
				})
			});
		}
		fieldset.add(newItemList);
	}

});