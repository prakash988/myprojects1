/**
 * Protocol Detail Sub Tab
 *
 * @author priyanka.khatawate
 * @since 24-09-2020
 */
Ext.define('PSAFS.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTab', {
	extend: 'BC.component.form.FormPanel',
	alias: 'widget.psafsProtocolDetailBaseDataSubTab',

	mixins: ['BC.component.tab.mixin.SubTabMixin'],

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.ComboBox',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextArea',
		'BC.component.multiselector.MultiSelectorField',
		'BC.utils.DateUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.Form',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.multiselector.PromoCodeMultiSelectorSearch',
		'PSAFS.component.protocol.benefitGrid.ProtocolBenefitGrid',
		'PSAFS.component.protocol.request.ProtocolRequestCreateButton',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel',
		'PSAFS.modelGen.protocol.base.ProtocolITOModel',
		'PSAFS.modelGen.protocol.base.ProtocolPaymentTermOTOModel',
		'PSAFS.modelGen.system.AreaAssigmentOTOModel',
		'PSAFS.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTabController',
		'PSAFS.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTabViewModel'
	],

	controller: /* */  'psafsProtocolDetailBaseDataSubTabController',
	viewModel: { type: 'psafsProtocolDetailBaseDataSubTabViewModel' },

	title: PSAFS.i18n.text.PROTOCOL_DETAIL,

	modeHolder: true,
	bind: {
		mode: '{subTabMode}'
	},
	scrollable: true,

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{protocolBaseData.protocolBaseDataModificationPermissionLevel}'
			}
		}),
		{
			xtype: 'psafsProtocolRequestCreateButton',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				protocolId: '{protocolId}',
				permissionLevel: '{protocolRequestCreationPermissionLevel}'
			}
		}, {
			xtype: 'psafsProtocolRequestCreateButton',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			iconCls: 'fa fa-ban',
			text: PSAFS.i18n.text.protocol.detail.discountLines.button.text.CANCEL_PROTOCOL,
			protocolRequestCreationUrl: 'protocolRequest/createProtocolCancellationRequest.json',
			bind: {
				protocolId: '{protocolId}',
				permissionLevel: '{protocolCancellationRequestCreationPermissionLevel}'
			}
		},
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	/**
	 * @event datachanged
	 * @param {PSAFS.protocol.base.ProtocolCreationResultOTO} arg
	 */

	markEditableFields: true,
	bindToRecord: 'protocolBaseData',

	layout: {
		type: 'vbox'
	},

	fieldDefaults: {
		labelWidth: 160
	},

	items: [
		{
			xtype: 'fieldset',
			title: PSAFS.i18n.text.DETAIL_INFORMATION_OF_THE_PROTOCOL,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			padding: '2 0 5 0',
			width: 1200,
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'hbox'
					},
					padding: '0 14 10',
					style: 'border-bottom: 1px solid lightgrey;',
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'form'
							},
							items: [
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									items: [
										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.MARKET,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.market,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.marketFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											defaultBindProperty: 'selection',
											listeners: {
												select: 'onMarketSelect'
											},
											width: 450
										},
										{
											xtype: 'bcDisplayField',
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.marketCode,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.marketFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											iconMapper: PSAFS.IconClassMap.marketCode,
											margin: '0 0 0 10',
											width: 30
										}
									]
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									items: [
										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.BRAND,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.mandant,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.mandantFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											defaultBindProperty: 'selection',
											queryCaching: false,
											forceSelection: true,
											bind: {
												store: '{mandantStore}'
											},
											listeners: {
												select: 'onMandantSelect'
											},
											width: 450

										},
										{
											xtype: 'bcDisplayField',
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.mandantCode,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.mandantFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											iconMapper: PSAFS.IconClassMap.mandantCode,
											margin: '0 0 0 10',
											width: 30
										}
									]
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									items: [
										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.protocol.baseData.text.PROTOCOL_OWNER_AREA,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolOwnerArea,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolOwnerAreaFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											defaultBindProperty: 'selection',
											queryCaching: false,
											queryParam: 'query',
											minChars: 2,
											forceSelection: true,
											bind: {
												behavior: '{protocolOwnerAreaBehavior}',
												store: '{protocolOwnerStore}'
											},
											listConfig: {
												width: 250
											},
											matchFieldWidth: false,
											tpl: Ext.create('Ext.XTemplate',
												'<tpl for=".">',
												'<div class="x-boundlist-item" style="border-bottom:1px solid #f0f0f0;">',
												'<div>{text} &nbsp; {responsibleUserName}</div>',
												'</div>',
												'</tpl>'
											),
											width: 250,
											listeners: {
												select: 'onProtocolOwnerSelect'
											}
										},
										{
											xtype: 'bcDisplayField',
											metadata: [
												PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolOwnerArea,
												PSAFS.modelGen.system.AreaAssigmentOTOModel.metadata.responsibleUserName
											],
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolOwnerAreaFieldPermissionLevel,
											tooltip: true,
											margin: '0 0 0 10',
											width: 230
										}
									]
								}
							]
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox'
							},
							flex: 1,
							defaults: {
								labelWidth: 110
							},
							margin: '0 0 0 42',
							items: [
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.CREATE_DATE1,
									metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.createdAt,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.CHANGE_DATE,
									metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.changedAt,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly
								}
							]
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox'
							},
							flex: 1,
							defaults: {
								labelWidth: 110
							},
							items: [
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.CREATE_USER,
									metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.createdByUserName,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.CHANGE_USER,
									metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.changedByUserName,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly
								}
							]
						}


					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							padding: '14 14',
							width: 518,
							items: [
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									defaults: {
										xtype: 'bcDateField',
										altFormats: '',
										formatText: '',
										// ariaHelp: ''
									},
									items: [
										{
											fieldLabel: PSAFS.i18n.text.PERIOD,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.validSince,
											reference: 'validSinceField',
											listeners: {
												change: 'onValidSinceChange',
												blur: 'onValidSinceBlur'
											},
											bind: {
												behavior: '{validFromBehavior}',
												maxValue: '{effectiveMaximalValidSince}',
												minValue: '{minimalValidSince}',
												fieldStyle: '{validSinceFieldStyle}'
											},
											width: 300
										},
										{
											fieldLabel: PSAFS.i18n.text.TILL,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.validUntil,
											reference: 'validUntilField',
											listeners: {
												change: 'onValidUntilChange'
											},
											bind: {
												behavior: '{validUntilBehavior}',
												minValue: '{protocolBaseData.validSince}'
											},
											bindOn: 'both',
											labelWidth: 50,
											padding: '0 0 0 10px',
											flex: 1
										}]
								},
								{
									xtype: 'bcKeyValueCombo',
									reference: 'protocolTypeField',
									fieldLabel: PSAFS.i18n.text.PROTOCOL_TYPE,
									metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolType,
									permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolTypeFieldPermissionLevel,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									defaultBindProperty: 'selection',
									forceSelection: true,
									queryCaching: false,
									bind: {
										behavior: '{protocolTypeBehavior}',
										store: '{protocolTypeStore}'
									},
									listeners: {
										select: 'onProtocolTypeSelect'
									}
								},
								{
									xtype: 'bcDisplayField',
									metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.buybackType,
									fieldLabel: PSAFS.i18n.text.BUY_BACK_TYPE,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
								},
								{
									xtype: 'fieldcontainer',
									fieldLabel: PSAFS.i18n.text.P_LEVEL_SALES_TYPE,
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									items: [
										{
											xtype: 'bcDisplayField',
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolLevel,
											flex: 1
										},
										{
											xtype: 'bcDisplayField',
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.salesType,
											flex: 1
										}
									]
								},
								{
									xtype: 'container',
									layout: {
										type: 'vbox',
										align: 'stretch'
									},
									hidden: true,
									bind: {
										hidden: '{!protocolBaseData.protocolType}'

									},
									width: 500,
									items: [
										{
											xtype: 'bcMultiSelectorField',
											fieldLabel: PSAFS.i18n.text.PROMO_CODE,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.promoCodeList,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.promoCodeFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											listeners: {
												change: 'onPromoCodeChange'
											},
											multiSelector: {
												bind: {
													store: '{promoCodeStore}'
												},
												viewConfig: {
													cellTpl: [
														'<td class="{tdCls}" {tdAttr} {cellAttr:attributes}',
														' style="width:{column.cellWidth}px;',
														'{% if(values.tdStyle){out.push(values.tdStyle);}%}"',
														'{% if (values.column.cellFocusable === false) {%}',
														' role="presentation"',
														'{% } else { %}',
														' role="{cellRole}" tabindex="-1"',
														'{% } %}',
														'  data-columnid="{[values.column.getItemId()]}">',
														'<div {unselectableAttr}',
														'<tpl if="record.data.showPromoCodeValidity">',
														' style="display:flex;justify-content:space-between;"',
														'</tpl>',
														' class="' + Ext.baseCSSPrefix + 'grid-cell-inner {innerCls}" ',
														'style="text-align:{align};',
														'{% if (values.style) {out.push(values.style);} %}" ',
														'{cellInnerAttr:attributes}>{value}',
														'<tpl if="record.data.showPromoCodeValidity">',
														'<span>',
														' <span<tpl if="record.data.validSinceWarning"> style="color:red"</tpl>>{% out.push(this.convertDate(values.record.data.validSince)) %}</span>',
														' - ',
														' <span<tpl if="record.data.validUntilWarning"> style="color:red"</tpl>>{% out.push(this.convertDate(values.record.data.validUntil)) %}</span>',
														'</span>',
														'</tpl>',
														'</div>',
														'</td>',
														{
															priority: 0,
															convertDate: function (date) {
																return BC.utils.DateUtils.formatDate(date, BC.utils.DateUtils.formats.DATE_ONLY);
															}
														}
													],
												},

												selectToolConfig: {
													bind: {
														permissionLevel: '{protocolBaseData.' + PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.promoCodeFieldPermissionLevel.name + '}'
													},
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
												},

												search: {
													xtype: 'psafsPromoCodeMultiSelectorSearch',
													bind: {
														store: '{searchPromoCodeStore}'
													},
													width: 500
												},
												height: 100,
											},
											height: 100,
										},
										{
											xtype: 'bcComboBox',
											fieldLabel: PSAFS.i18n.text.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTab.TCOCODE,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.tcoCode,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.tcoCodePermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											forceSelection: true,
											editable: false,
											queryCaching: false,
											bind: {
												store: '{tcoCodeStore}',
											},
											listeners: {
												select: 'onProtocolFinancingTypeSelect'
											}
										},
										{
											xtype: 'bcComboBox',
											fieldLabel: PSAFS.i18n.text.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTab.CASHCCBCODE,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.cashCcbCode,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.cashCcbCodePermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											maxLength: PSAFS.modelGen.protocol.base.ProtocolITOModel.metadata.cashCcbCode.maxLength,
											enforceMaxLength: true,
											editable: true,
											forceSelection: false,
											queryCaching: false,
											bind: {
												store: '{cashCcbCodeStore}',
											},
											listeners: {
												change: 'onCashCcbCodeChange'
											}
										},
										{
											xtype: 'bcComboBox',
											fieldLabel: PSAFS.i18n.text.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTab.LEASERCCBCODE,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.leaserCcbCode,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.leaserCcbCodePermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											maxLength: PSAFS.modelGen.protocol.base.ProtocolITOModel.metadata.leaserCcbCode.maxLength,
											enforceMaxLength: true,
											editable: true,
											forceSelection: false,
											queryCaching: false,
											bind: {
												store: '{leaserCcbCodeStore}',
											},
											listeners: {
												change: 'onLeaserCcbCodeChange'
											}
										},
										{
											xtype: 'bcComboBox',
											fieldLabel: PSAFS.i18n.text.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTab.PROTOCOLFINANCINGTYPE,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolFinancingType,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolFinancingTypePermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											defaultBindProperty: 'selection',
											forceSelection: true,
											queryCaching: false,
											bind: {
												store: '{protocolFinancingTypeStore}',
											},
											listeners: {
												select: 'onProtocolFinancingTypeSelect'
											}
										},
										{
											xtype: 'bcKeyValueCombo',
											reference: 'protocolState',
											fieldLabel: PSAFS.i18n.text.STATUS,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolState,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolStatePermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											defaultBindProperty: 'selection',
											editable: false,
											forceSelection: true,
											queryCaching: false,
											bind: {
												store: '{protocolStateStore}',
												behavior: '{protocolStateBehavior}'
											},
											listeners: {
												select: 'onProtocolStateSelect'
											}
										},
										{
											xtype: 'bcKeyValueCombo',
											reference: 'responsibleUserGroup',
											fieldLabel: PSAFS.i18n.text.RESPONSIBLE,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.responsibleUserGroup,
											defaultBindProperty: 'selection',
											forceSelection: true,
											queryMode: 'local',
											bind: {
												behavior: '{responsibleUserGroupBehavior}',
												store: '{responsibleUserGroupStore}'
											},
											listeners: {
												expand: 'onResponsibleUserGroupExpand'
											}
										},
										{
											xtype: 'fieldcontainer',
											fieldLabel: PSAFS.i18n.text.PROTOCOL,
											layout: {
												type: 'hbox'
											},
											items: [
												{
													xtype: 'bcCheckBox',
													boxLabel: PSAFS.i18n.text.SENT_TO_CUSTOMER,
													metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.sentToCustomer,
													permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.isSentToCustomerFlagPermissionLevel,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
													flex: 2
												},
												{
													xtype: 'bcCheckBox',
													boxLabel: PSAFS.i18n.text.SIGNED_BY_CUSTOMER,
													metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.signed,
													permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.isSentToCustomerFlagPermissionLevel,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
													flex: 2
												}
											]
										},
										{
											xtype: 'bcCheckBox',
											fieldLabel: PSAFS.i18n.text.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTab.confidential.LABEL,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.confidential,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.isConfidentialFlagPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											listeners: {
												change: 'onConfidentialChange'
											}
										}
									]
								}
							]
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							margin: '0 0 0 30',
							width: 620,
							items: [
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									height: 120,
									items: [
										{
											xtype: 'bcTextArea',
											labelAlign: 'top',
											fieldLabel: PSAFS.i18n.text.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTab.field.COMMENT,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.comment,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.commentPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											width: 300
										},
										{
											xtype: 'bcTextArea',
											labelAlign: 'top',
											margin: '0 0 0 10',
											fieldLabel: PSAFS.i18n.text.COMMENTS_INTERNAL,
											metadata: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.internalComment,
											permissionLevel: PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.internalCommentPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											width: 300
										}
									]
								},
								{
									xtype: 'fieldset',
									title: '<strong>' + PSAFS.i18n.text.protocolDetail.benefitList.fieldset.title.ADDITIONAL_BENEFITS + '</strong>',
									minHeight: 220,
									hidden: true,
									padding: '10',
									bind: {
										hidden: '{protocolBenefitFieldsetHidden}'
									},
									items: [
										{
											xtype: 'psafsProtocolBenefitGrid',

											availableBenefitListUrl: 'protocol/readAvailableProtocolBenefitList.json',
											bind: {
												benefitList: '{protocolBaseData.protocolBenefitList}',
												permissionLevel: '{protocolBaseData.protocolBenefitListPermissionLevel}',
												availableBenefitListExtraParams: '{availableProtocolBenefitListExtraParams}'
											}

										}
									]
								},
								{
									xtype: 'fieldset',
									title: '<strong>' + PSAFS.i18n.text.protocolDetail.benefitList.fieldset.title.PAYMENT_TERMS + '</strong>',
									// minHeight: 220,
									// hidden: true,
									padding: '10',
									defaults: {
										xtype: 'container',
										defaults: {
											xtype: 'bcDisplayField',
											labelWidth: 120,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll
										}
										// width: 250,
									},
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									items: [
										{
											margin: '0 40 0 0',
											items: [
												{
													fieldLabel: PSAFS.i18n.text.protocolDetail.benefitList.fieldset.payment_terms.paymentTermLeadTimeType.LABEL,
													metadata: [
														PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolPaymentTerm,
														PSAFS.modelGen.protocol.base.ProtocolPaymentTermOTOModel.metadata.paymentTermLeadTimeType
													]
												},
												{
													fieldLabel: PSAFS.i18n.text.protocolDetail.benefitList.fieldset.payment_terms.paymentTermLeadTime.LABEL,
													metadata: [
														PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolPaymentTerm,
														PSAFS.modelGen.protocol.base.ProtocolPaymentTermOTOModel.metadata.paymentTermLeadTime
													],
													renderer: function (value) {
														if (value) {
															return value + ' ' + PSAFS.i18n.text.protocolDetail.benefitList.fieldset.payment_terms.paymentTermLeadTime.DAYS;
														} else {
															return '';
														}
													}
												}
											]
										},
										{
											items: [
												{
													xtype: 'bcDisplayField',
													fieldLabel: PSAFS.i18n.text.protocolDetail.benefitList.fieldset.payment_terms.validSince.LABEL,
													metadata: [
														PSAFS.modelGen.protocol.base.ProtocolBaseDataOTOModel.metadata.protocolPaymentTerm,
														PSAFS.modelGen.protocol.base.ProtocolPaymentTermOTOModel.metadata.validSince
													],
													renderer: function (value) {
														if (value) {
															return BC.utils.DateUtils.formatDate(value, BC.utils.DateUtils.formats.DATE_ONLY);
														} else {
															return '';
														}
													}
												}
											]
										}
									]
								}
							]
						}

					]
				}
			]
		}
	]
});