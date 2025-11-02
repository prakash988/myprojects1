/**
 * @author adam.dressler
 * @since 03.05.2018
 */
Ext.define('PSAFS.view.common.partner.DealerContactPersonDetailForm', {
	extend: 'PSAFS.component.form.FormPanel',
	alias: 'widget.psafsDealerContactPersonDetailForm',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'BC.view.tab.SlaveTabPanel',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel',
		'PSAFS.view.common.partner.CustomerPersonCareSubTab',
		'PSAFS.view.common.partner.CustomerPersonContactConsentSubTab',
		'PSAFS.view.common.partner.CustomerPersonInterestSubTab',
		'PSAFS.view.common.partner.CustomerPersonOtherPersonalDataSubTab',
		'PSAFS.view.common.partner.DealerContactPersonDetailFormController',
		'PSAFS.view.common.partner.DealerContactPersonDetailFormViewModel'
	],

	viewModel: { type: 'psafsDealerContactPersonDetailFormViewModel' },
	controller: 'psafsDealerContactPersonDetailFormController',

	markEditableFields: true,
	trackResetOnLoad: true,

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	bodyPadding: 0,

	items: [
		{
			xtype: 'container',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			autoScroll: true,
			height: 115,
			padding: 10,
			defaults: {
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					xtype: 'bcTextField',
					labelWidth: 80,
					margin: '3 0 0 0',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
				},
				minWidth: 300,
				height: 95,
				flex: 1
			},
			items: [
				{
					items: [
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.JOB,
							metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.jobName
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.common.field.label.SALUTATION,
							editable: false,
							forceSelection: true,
							metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.salutation,
							bind: {
								store: '{salutationStore}'
							}
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.TITLE,
							metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.title
						}
					]
				},
				{
					margin: '0 20',
					items: [
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.FIRSTNAME,
							metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.firstName
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.LASTNAME,
							metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.lastName
						},
						{
							xtype: 'fieldcontainer',
							fieldLabel: PSAFS.i18n.text.partner.dealerContactPerson.form.field.label.SECRETARY,
							layout: {
								type: 'hbox'
								//align: 'stretch'
							},
							reference: 'secretaryContainer',
							bind: {
								modeBehavior: '{newSecretaryComboModeBehavior}',
							},
							items: [
								{
									xtype: 'bcKeyValueCombo',
									//
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.secretaryCustomerPerson,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									editable: true,
									forceSelection: true,
									hideTrigger: true,
									minChars: 2,
									width: 215,
									flax: 1,
									queryParam: 'query',
									bind: {
										store: '{secretaryCustomerPersonStore}',
										modeBehavior: '{newSecretaryComboModeBehavior}',
										selection: '{secretaryComboSelection}'
									},
								},
								PSAFS.component.Button.createButtonNew({
									handler: 'onNewSecretary',
									text: '',
									tooltip: PSAFS.i18n.text.partner.dealerContactPerson.form.button.text.NEW_SECRETARY,
									formLine: true,
									margin: '1 0 0 4',
									width: 25,
									bind: {
										modeBehavior: '{newSecretaryBtnBehavior}'
									}
								}),
							]
						}
					]
				},
				{
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'fieldcontainer',
							layout: {
								type: 'hbox'
							},
							defaults: {
								xtype: 'bcTextField',
								labelWidth: 80,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
							},
							items: [
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.STREETANDNUMBER,
									flex: 1,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.street
								},
								{
									margin: '2 0 0 3',
									width: 65,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.streetNumber
								}
							]
						},
						{
							xtype: 'fieldcontainer',
							margin: '1 0 0 0',
							layout: {
								type: 'hbox'
							},
							defaults: {
								xtype: 'bcTextField',
								labelWidth: 80,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
							},
							items: [
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.CITYANDZIP,
									width: 150,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.zip
								},
								{
									margin: '2 0 0 3',
									flex: 1,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.city
								}
							]
						},
						PSAFS.component.Button.createButtonEdit({
							text: PSAFS.i18n.text.customer.person.btn.ADOPTCUSTOMERADDRESS,
							iconCls: '',
							highlight: true,
							formLine: true,
							margin: '3 0 0 0',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
							handler: 'insertCustomerAddress',
							bind: {
								modeBehavior: '{adoptBtnModeBehavior}'
							}
						})
					]
				}
			]
		},
		{
			xtype: 'bcSlaveTabPanel',
			reference: 'slaveTabPanel',
			flex: 1,
			height: 380,
			padding: '0',
			defaultActiveTabPermissionName: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.customerPersonBaseDataViewingPermissionLevel.name,
			tabItems: [
				{
					xtype: 'psafsCustomerPersonOtherPersonalDataSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.customerPersonBaseDataViewingPermissionLevel.name
				},
				{
					xtype: 'psafsCustomerPersonInterestSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.customerPersonInterestDataViewingPermissionLevel.name
				},
				{
					xtype: 'psafsCustomerPersonCareSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.customerPersonCareDataViewingPermissionLevel.name
				},
				{
					xtype: 'psafsCustomerPersonContactConsentSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.customerPersonContactConsentDataViewingPermissionLevel.name
				}
			],
			bind: {
				tabPermissions: '{dialogRecord}'
			}
		}
	]
});