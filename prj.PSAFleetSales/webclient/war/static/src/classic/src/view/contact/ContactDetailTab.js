/**
 * ContactDetailTab
 *
 * @author Sreeraj Rajappan
 * @since 27-12-2017
 */
Ext.define('PSAFS.view.contact.ContactDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsContactDetailTab',

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TimeField',
		'BC.plugin.RefreshManagerPlugin',
		'BC.utils.BehaviorUtils',
		'BC.view.tab.SlaveTabPanel',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.Label',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.EnumMetadata',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactDetailOTOModel',
		'PSAFS.utils.MandantUtils',
		'PSAFS.view.contact.ContactDetailTabController',
		'PSAFS.view.contact.ContactDetailTabViewModel',
		'PSAFS.view.contact.document.ContactDocumentsSubTab',
		'PSAFS.view.contact.partner.ContactPartnerListSubTab',
		'PSAFS.view.contact.protocol.ContactProtocolListSubTab'
	],

	uses: [
		'PSAFS.view.common.contact.NewContactDialog',
		'PSAFS.view.customer.CustomerDetailTab'
	],

	viewModel: { type: 'psafsContactDetailTabViewModel' },
	controller: 'psafsContactDetailTabController',

	title: PSAFS.i18n.text.contact.title.CONTACT,

	modeHolder: true,
	bind: {
		mode: '{contactDetailTabMode}'
	},

	listeners: {
		render: 'onRender'
	},

	lazyItems: [{
		xtype: 'psafsNewContactDialog',
		lazyConfigName: 'newContactDialog'
	}],

	getCustomerDetailTabConfig: function () {
		return { xtype: 'psafsCustomerDetailTab' };
	},

	getContactDetailTabConfig: function () {
		return { xtype: 'psafsContactDetailTab' };
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonDelete({
			handler: 'onDelete',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{deleteBtnModeBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{editBtnModeBehavior}'
			}
		}),
		{
			xtype: 'button',
			highlight: true,
			text: '<span class="closedBtnIconHolder"></span>' + PSAFS.i18n.text.contact.btn.PREPAREONCLOSED,
			cls: 'prepareContactForCloseBtn',
			iconCls: 'fa fa-arrow-right',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{prepareContactForCloseBtnModeBehavior}'
			},
			handler: 'onClickBtnClosed'
		},
		{
			xtype: 'button',
			highlight: true,
			text: PSAFS.i18n.text.contact.button.GENERATECONTACT,
			cls: 'generateContactBtn',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{generateContactBtnModeBehavior}'
			},
			handler: 'onClickBtnGenerateContact'
		},
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	items: [
		{
			xtype: 'psafsHeaderContainer',
			autoScroll: true,
			height: 160,
			items: [
				{
					xtype: 'bcFormPanel',
					bindToRecord: 'contactDetailData',
					markEditableFields: true,
					padding: '0',
					bodyPadding: 0,
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					defaults: {
						xtype: 'container',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						minWidth: 350,
						flex: 1
					},
					items: [
						{
							items: [
								{
									xtype: 'container',
									height: 33,
									layout: 'hbox',
									reference: 'contactTypeContainer',
									defaults: {
										xtype: 'button',
										toggleGroup: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactType.name,
										style: 'margin-right:5px;',
										cls: 'focusButton ' + PSAFS.utils.MandantUtils.getMandantUI('contactType-button-', BC.userContext),
										width: 50,
										allowDepress: false,
										highlight: false,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
										handler: 'onContactTypeToggle',
										listeners: {
											beforetoggle: function (btn) {
												var tab = btn.up('psafsContactDetailTab');
												if (!tab.isVisible(true)) {
													return false
												}
											}
										}
									},
									items: [
										{
											xtype: 'label',
											html: PSAFS.i18n.text.contact.field.label.CONTACTTYPE + ":",
											cls: 'focusButton',
											width: 120,
											ui: undefined
										},
										{
											contactType: PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY,
											iconCls: 'fa fa-user'
										},
										{
											contactType: PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY_BY_DEALER,
											iconCls: 'fa fa-id-card'
										},
										{
											contactType: PSAFS.EnumMetadata.contact.ContactType.constants.EMAIL,
											iconCls: 'fa fa-envelope-o'
										},
										{
											contactType: PSAFS.EnumMetadata.contact.ContactType.constants.PHONE,
											iconCls: 'fa fa-phone'
										},
										{
											contactType: PSAFS.EnumMetadata.contact.ContactType.constants.OTHER,
											iconCls: 'fa fa-handshake-o'
										}
									]
								},
								{
									xtype: 'bcKeyValueCombo',
									fieldLabel: PSAFS.i18n.text.contact.field.label.RESPONSIBLEUSERNAME,
									editable: true,
									hideTrigger: true,
									minChars: 3,
									maxWidth: 420,
									labelWidth: 120,
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.responsibleUser,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
									margin: '3 0 0 0',
									queryParam: 'query',
									bind: {
										store: '{responsibleUserStore}'
									}
								},
								{
									xtype: 'bcKeyValueCombo',
									fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTCATEGORY,
									reference: 'contactCategoryCombo',
									editable: true,
									maxWidth: 420,
									labelWidth: 120,
									minChars: 3,
									allowBlank: false,
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactCategory,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
									margin: '3 0 0 0',
									queryParam: 'query',
									bind: {
										store: '{contactCategoryStore}'
									}
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									margin: '3 0 0 0',
									items: [
										{
											xtype: 'bcDateField',
											reference: 'contactStartDateField',
											anchor: '100%',
											width: 254,
											labelWidth: 120,
											allowBlank: false,
											fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTDATE,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactStartDate
										},
										{
											xtype: 'bcTimeField',
											reference: 'startTimeField',
											width: 80,
											margin: '0 0 0 3',
											editable: false,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											name: 'contactStartDateTime',
											listeners: {
												change: 'onContactStartDateTimeChange'
											},
											bind: {
												value: '{startDate}'
											}
										},
										{
											xtype: 'bcTimeField',
											reference: 'endTimeField',
											width: 80,
											margin: '0 0 0 3',
											editable: false,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactEndDate,
											listeners: {
												change: 'onContactEndDateTimeChange'
											},
											bind: {
												minValue: '{startDate}'
											}
										}
									]
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.contact.field.label.CONFIDENTIAL,
									labelWidth: 120,
									margin: '3 0 0 0',
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.isConfidential,
									renderer: 'isConfidentialFieldRenderer'
								}
							]
						},
						{
							defaults: {
								xtype: 'bcDisplayField',
								labelWidth: 120,
								height: 10
							},
							items: [
								{
									xtype: 'container',
									layout: 'vbox',
									height: 40,
									hidden: true,
									bind: {
										hidden: '{isDealerData}'
									},
									defaults: {
										xtype: 'bcDisplayField',
										labelWidth: 120,
										height: 10
									},
									items: [
										{
											fieldLabel: PSAFS.i18n.text.customer.field.label.NAMEORCOMPANY,
											metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.customerName,
											listeners: {
												change: 'onCustomerNameChange'
											}
										},
										{
											fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERTYPE,
											metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.customerType,
											renderer: function (val) {
												return Ext.isObject(val) ? val.text : val;
											}
										}
									]

								},
								{
									xtype: 'container',
									layout: 'vbox',
									height: 40,
									hidden: true,
									bind: {
										hidden: '{!isDealerData}'
									},
									defaults: {
										xtype: 'bcDisplayField',
										labelWidth: 120,
										height: 10
									},
									items: [
										{
											fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALERNAME,
											metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.dealerName
										}
									]
								},
								{
									fieldLabel: PSAFS.i18n.text.contact.field.label.SALESAREANAMEANDRESPONSIBLEKAMUSER,
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.salesAreaNameAndResponsibleKamUserName
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.STREETANDNUMBER,
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.streetAndNumber
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.CITYANDZIP,
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.zipAndCity
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.PHONE,
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.phone
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.FAX,
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.fax
								}
							]
						},
						{
							defaults: {
								xtype: 'bcDisplayField',
								labelWidth: 130,
								height: 10
							},
							items: [
								{
									fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTSTATE,
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.trafficLight,
									renderer: 'trafficLightRenderer'
								},
								{
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactCreatedByUserName,
									fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTCREATEDBYUSERNAME
								},
								{
									fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTCREATEDATE,
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactCreatedAt
								},
								{
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactChangedByUserName,
									fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTCHANGEDBYUSERNAME
								},
								{

									fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTCHANGEDAT,
									metadata: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactChangedAt
								}
							]
						}
					]
				}
			]
		},
		{
			xtype: 'bcSlaveTabPanel',
			reference: 'contactDetailSlaveTabPanel',
			flex: 1,
			height: 300,
			plugins: [{
				ptype: 'bcRefreshManagerPlugin',
				xtypeDependencyMap: true,
				eventDependencyMap: {
					refresh: 'refresh',
					datachanged: 'refresh'
				}
			}],
			defaultActiveTabPermissionName: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.viewContactProtocolListPermissionLevel.name,
			tabItems: [
				{
					xtype: 'psafsContactPartnerListSubTab',
					tabPermissionName: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.viewContactParticipantListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsContactProtocolListSubTab',
					tabPermissionName: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.viewContactProtocolListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsContactDocumentsSubTab',
					tabPermissionName: PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.viewContactDocumentListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				}
			],
			bind: {
				tabPermissions: '{contactDetailData}'
			}
		}
	]
});