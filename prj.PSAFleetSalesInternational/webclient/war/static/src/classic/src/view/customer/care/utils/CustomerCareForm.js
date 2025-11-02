/**
 * Customer Care Form
 *
 * @author adam.dressler
 * @since 24.01.2018
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerCareForm', {
	extend: 'PSAFS.component.form.FormPanel',
	alias: 'widget.psafsCustomerCareForm',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.DynamicLight',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerCareDataOTOModel',
		'PSAFS.view.customer.care.utils.CustomerAreaAssignment',
		'PSAFS.view.customer.care.utils.CustomerCareFormController',
		'PSAFS.view.customer.care.utils.CustomerCareFormViewModel'
	],

	config: {
		/**
		 * @cfg (PSAFS.customer.CustomerCareDataOTO} customerCareData) data which are loaded into the form
		 */
		customerCareData: null
	},

	/** @param {PSAFS.customer.CustomerCareDataOTO} customerCareData */
	updateCustomerCareData: function (customerCareData) {
		const vm = this.getViewModel(),
			con = this.getController(),
			metadata = PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata;


		vm.set('customerCareData', null);
		vm.notify();
		vm.set('customerCareData', customerCareData);
		vm.set('fieldDescriptorList', customerCareData.fieldDescriptorList);
		vm.set(metadata.customerCareDataModificationPermissionLevel.name, customerCareData.customerCareDataModificationPermissionLevel);

		con.fillIfdbFieldset(customerCareData);
	},

	doAdditionalValidation: function () {
		return this.lookupController().doAdditionalValidation();
	},

	listeners: {
		afterSwitchMode: function (mode) {
			this.getViewModel().set('CustomerCareFormMode', mode);
		}
	},

	scrollable: true,

	markEditableFields: true,

	controller: /*  */ 'psafsCustomerCareFormController',
	viewModel: { type: 'psafsCustomerCareFormViewModel' },

	layout: {
		type: 'hbox'
	},

	cls: 'topPaddingZero',

	bind: {
		fieldDescriptorList: '{fieldDescriptorList}'
	},

	width: 1100,

	items: [
		{
			xtype: 'fieldset',
			title: '<strong>' + PSAFS.i18n.text.customer.care.title.CLASSIFICATION + '</strong>',
			layout: {
				type: 'vbox'
			},
			flex: 1,
			minHeight: 410,
			maxWidth: 550,
			defaults: {
				labelWidth: 200,
			},
			margin: '0 20 0 0',
			items: [
				{
					xtype: 'bcCheckBox',
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.PUBLIC_ADMINISTRATION,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.publicCompany,
					permissionLevel: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.publicCompanyFieldPermissionLevel,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.BRANCH,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerBranch,
					permissionLevel: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerBranchFieldPermissionLevel,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					editable: true,
					forceSelection: true,
					minChars: 1,
					hidden: true,
					queryParam: 'likeString',
					width: '100%',
					bind: {
						store: '{customerBranchStore}'
					}
				},
				{
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.ACTIVITY_CODE,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					width: '80%',
					permissionLevel: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerActivityCodeFieldPermissionLevel,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerActivityCode,
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.field.label.CLIENT_PERIMETER,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerCategory,
					permissionLevel: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerCategoryFieldPermissionLevel,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					defaultBindProperty: 'selection',
					editable: false,
					width: '100%',
					bind: {
						store: '{customerCategoryStore}'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_BUSINESS_CLASSIFICATION,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerBusinessClassification,
					permissionLevel: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerBusinessClassificationFieldPermissionLevel,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					defaultBindProperty: 'selection',
					editable: false,
					width: '100%',
					bind: {
						store: '{customerBusinessClassificationStore}'
					}
				},
				{
					xtype: 'bcTextField',
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerBranchExperience,
					permissionLevel: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerBranchExperienceFieldPermissionLevel,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					width: '80%',
					bind: {
						fieldLabel: '{customerBranchExperienceLabel}',
					}
				},
				{
					xtype: 'bcTextArea',
					fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_BRANCH_EXPERIENCE_COMMENT,
					labelStyle: 'vertical-align: top; padding-top: 5px',
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerBranchExperienceComment,
					permissionLevel: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerBranchExperienceCommentFieldPermissionLevel,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
					width: '100%'
				},
				{
					xtype: 'container',
					padding: '8 0',
					layout: {
						type: 'hbox'
					},
					items: [
						{
							xtype: 'bcKeyValueCombo',
							metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerTrafficLight,
							permissionLevel: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerTrafficLightFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							reference: 'customerTrafficLightField',
							defaultBindProperty: 'selection',
							labelWidth: 200,
							bind: {
								fieldLabel: '{trafficLightLabel}',
								store: '{customerTrafficLightStore}'
							},
							editable: false,
							width: '100'
						},

						{
							xtype: 'psafsDynamicLight',
							bind: {
								color: '{customerCareData.customerTrafficLight.color}',
								permissionLevel: '{customerCareData.customerTrafficLightFieldPermissionLevel}'
							},
							margin: '0 30'
						},
					]
				},

				{
					xtype: 'bcTextArea',
					fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_TRAFFIC_LIGHT_COMMENT,
					labelStyle: 'vertical-align: top; padding-top: 5px',
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerTrafficLightComment,
					permissionLevel: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerTrafficLightCommentFieldPermissionLevel,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
					width: '100%',
					margin: '0 0 10 0'
				},
			]
		},
		{
			xtype: 'container',
			flex: 1,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			minHeight: 380,
			items: [
				{
					xtype: 'psafsCustomerAreaAssignment',
					dialogParentResolver: function () {
						return this.up('psafsCustomerCareForm').up();
					},
					bind: {
						customerAreaAssigmentData: '{customerCareData.customerAreaAssigment}',
						customerId: '{customerCareData.customerId}',
						customerCareType: '{customerCareData.customerCareType}',
						internationalCustomer: '{customerCareData.internationalCustomer}',
						parentCmpMode: '{CustomerCareFormMode}'
					}
				},
				{
					xtype: 'fieldset',
					title: '<strong>' + PSAFS.i18n.text.customer.care.title.IFDB_SOURCE_ID + '</strong>',
					maxWidth: 750,
					maxHeight: 700,
					scrollable: true,
					reference: 'ifdbSourceIdFieldset',
				}
			]
		}
	],

	getCustomerAssigmentCmp: function () {
		return this.down('psafsCustomerAreaAssignment');
	},

	getCustomerCareITO: function () {
		return this.getController().createCustomerCareITO();
	}
});
