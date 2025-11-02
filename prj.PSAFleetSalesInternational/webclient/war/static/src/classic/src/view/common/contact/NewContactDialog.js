/**
 * NewContactDialog
 *
 * @author Sreeraj Rajappan
 * @since 14-12-2017
 */
Ext.define('PSAFS.view.common.contact.NewContactDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsNewContactDialog',

	useDefaultPadding: true,

	requires: [
		'BC.ToMetadata',
		'BC.component.form.DateField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.RadioGroup',
		'BC.component.form.TimeField',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.Label',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.EnumMetadata',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.NewContactForModificationOTOModel',
		'PSAFS.view.common.contact.NewContactDialogController',
		'PSAFS.view.common.contact.NewContactDialogViewModel'
	],

	uses: [
		'PSAFS.view.contact.ContactDetailTab'
	],

	viewModel: { type: 'psafsNewContactDialogViewModel' },
	controller: 'psafsNewContactDialogController',

	getContactDetailTabConfig: function () {
		return { xtype: 'psafsContactDetailTab' };
	},

	width: 500,
	closable: false,
	constrain: true,
	modal: true,

	title: PSAFS.i18n.text.contact.dialog.title.CONTACTCREATION,

	modeHolder: true,
	autoForceMode: true,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'dialogRecord',
		flex: 1,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonSave({
				handler: 'onContactDialogSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onContactDialogClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			})
		],

		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		defaults: {
			margin: '3 0 0 0',
			labelWidth: 120
		},
		items: [
			{
				xtype: 'bcRadioGroup',
				metadata: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactTargetType,
				dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
				fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTTARGETNAME,
				vertical: false,
				anchor: '100%',
				disabled: true,
				// autoHeight: true,
				bind: {
					disabled: '{isContactTargetTypeDisabled}'
				},
				defaults: {
					defaultBindProperty: null
				},
				listeners: {
					change: 'onTargetTypeChange'
				},
				items: [
					{
						boxLabel: PSAFS.i18n.text.customer.title.CUSTOMER,
						name: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactTargetType.name,
						inputValue: PSAFS.EnumMetadata.contact.ContactTargetType.constants.CUSTOMER.name
					},
					{
						boxLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
						name: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactTargetType.name,
						margin: '0 0 0 10',
						inputValue: PSAFS.EnumMetadata.contact.ContactTargetType.constants.DEALER.name
					}
				]
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
				editable: true,
				hideTrigger: true,
				minChars: 3,
				metadata: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.dealer,
				hidden: true,
				disabled: true,
				allowBlank: false,
				queryParam: 'query',
				listeners: {
					change: 'onDealerChange'
				},
				bind: {
					store: '{contactDealersStore}',
					hidden: '{dealerComboHidden}',
					disabled: '{isDealerComboDisabled}'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.customer.title.CUSTOMER,
				editable: true,
				hideTrigger: true,
				minChars: 3,
				metadata: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.customer,
				hidden: true,
				disabled: true,
				allowBlank: false,
				queryParam: 'query',
				listeners: {
					change: 'onCustomerChange'
				},
				bind: {
					store: '{contactCustomersStore}',
					hidden: '{!dealerComboHidden}',
					disabled: '{isCustomerComboDisabled}'
				}
			},
			{
				xtype: 'bcRadioGroup',
				metadata: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactState,
				dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
				fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTSTATE,
				vertical: false,
				anchor: '100%',
				disabled: true,
				// autoHeight: true,
				bind: {
					disabled: '{isContactStateDisabled}'
				},
				defaults: {
					defaultBindProperty: null
				},
				listeners: {
					change: 'onContactStateChange'
				},
				items: [
					{
						boxLabel: PSAFS.i18n.text.contact.field.label.CLOSEDCONTACT,
						name: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactState.name,
						inputValue: PSAFS.EnumMetadata.contact.ContactState.constants.CLOSED.name
					},
					{
						boxLabel: PSAFS.i18n.text.contact.field.label.PLANNEDCONTACT,
						name: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactState.name,
						margin: '0 0 0 10',
						inputValue: PSAFS.EnumMetadata.contact.ContactState.constants.PLANNED.name
					}
				]
			},
			{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				reference: 'contactTypeContainer',
				defaults: {
					xtype: 'button',
					toggleGroup: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactType.name + 'test',
					cls: 'focusButton ' + 'contactType-button-psa',
					formLine: true,
					flex: 1,
					allowDepress: false,
					highlight: false,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					handler: 'onContactTypeToggle',
					listeners: {
						beforetoggle: function (btn) {
							var tab = btn.up('psafsNewContactDialog');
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
						width: 125,
						flex: 0,
						ui: undefined
					},
					{
						tooltip: PSAFS.i18n.text.contact.contacttype.PERSONALLY,
						contactType: PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY,
						iconCls: 'fa fa-user'
					},
					{
						tooltip: PSAFS.i18n.text.contact.contacttype.PERSONALLYBYDEALER,
						contactType: PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY_BY_DEALER,
						iconCls: 'fa fa-id-card'
					},
					{
						tooltip: PSAFS.i18n.text.contact.contacttype.EMAIL,
						contactType: PSAFS.EnumMetadata.contact.ContactType.constants.EMAIL,
						iconCls: 'fa fa-envelope'
					},
					{
						tooltip: PSAFS.i18n.text.contact.contacttype.PHONE,
						contactType: PSAFS.EnumMetadata.contact.ContactType.constants.PHONE,
						iconCls: 'fa fa-phone'
					},
					{
						tooltip: PSAFS.i18n.text.contact.contacttype.OTHER,
						contactType: PSAFS.EnumMetadata.contact.ContactType.constants.OTHER,
						style: 'margin: 0;',
						iconCls: 'fa fa-handshake'
					}
				]
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTCATEGORY,
				reference: 'contactCategoryCombo',
				editable: true,
				minChars: 3,
				allowBlank: false,
				queryCaching: false,
				metadata: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactCategory,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				labelStyle: 'padding-top: 2px !important;',
				queryParam: 'query',
				bind: {
					disabled: '{customerCategoryDisabled}',
					store: '{contactCategoryStore}'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.contact.field.label.RESPONSIBLEUSERNAME,
				editable: true,
				hideTrigger: true,
				minChars: 3,
				queryCaching: false,
				metadata: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.responsibleUser,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				labelStyle: 'padding-top: 2px !important;',
				queryParam: 'searchPattern',
				bind: {
					disabled: '{responsibleUserDisabled}',
					store: '{responsibleUserStore}'
				}
			},
			{
				xtype: 'container',
				layout: 'hbox',
				items: [
					{
						xtype: 'bcDateField',
						anchor: '100%',
						flex: 1,
						labelWidth: 120,
						// height: 28,
						allowBlank: false,
						margin: '0 0 0 0',
						fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTDATE,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						metadata: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactStartDate,
						bind: {
							minValue: '{minDate}',
							maxValue: '{maxDate}'
						}
					},
					{
						xtype: 'bcTimeField',
						reference: 'contactStartTimeField',
						width: 100,
						// height: 28,
						margin: '0 0 0 3',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						name: 'contactStartDateTime',
						allowBlank: false,
						editable: false,
						//value: '08:00',
						listeners: {
							change: 'onStartDateTimeChange'
						},
						bind: {
							value: '{startTime}'
						}
					},
					{
						xtype: 'bcTimeField',
						reference: 'contactEndTimeField',
						width: 100,
						// height: 28,
						margin: '0 0 0 3',
						editable: false,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						metadata: PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactEndDate,
						listeners: {
							change: 'onEndDateTimeChange'
						},
						bind: {
							value: '{endTime}',
							minValue: '{minTime}'
						}
					}
				]
			}
		]
	}
});