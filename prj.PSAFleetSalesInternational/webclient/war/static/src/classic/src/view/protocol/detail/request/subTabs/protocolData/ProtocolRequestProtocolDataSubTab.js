/**
 * Protocol Request - Protocol Data - SubTab
 *
 * @author petr.darbujan
 * @since 14.11.2022
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolRequestProtocolDataSubTab',

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.TextArea',
		'BC.component.multiselector.MultiSelectorField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.component.multiselector.PromoCodeMultiSelectorSearch',
		'PSAFS.component.protocol.benefitGrid.ProtocolBenefitGrid',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestProtocolDataOTOModel',
		'PSAFS.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTabController',
		'PSAFS.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTabViewModel'
	],

	uses: [
		'BC.utils.DateUtils'
	],

	viewModel: { type: 'psafsProtocolRequestProtocolDataSubTabViewModel' },
	controller: /*  */ 'psafsProtocolRequestProtocolDataSubTabController',

	title: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.TITLE,

	modeHolder: true,
	bind: {
		mode: '{subTabMode}'
	},
	scrollable: true,
	markEditableFields: true,

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{protocolData.protocolRequestProtocolDataModificationPermissionLevel}'
			}
		}),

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

	listeners: {
		render: 'onRefresh',
	},

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'protocolData',
			fieldDefaults: {
				labelWidth: 200,
			},
			scrollable: true,
			minWidth: 1320,
			items: [
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.fieldset.TITLE,
					layout: {
						type: 'hbox',
					},
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							flex: 1,
							items: [
								{
									xtype: 'fieldcontainer',
									fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.field.CURRENTPROMOCODELIST,
									layout: 'hbox',
									items: [
										{
											xtype: 'bcDisplayField',
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestProtocolDataOTOModel.metadata.currentValidSince
										},
										{
											xtype: 'bcDisplayField',
											fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.TILL,
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestProtocolDataOTOModel.metadata.currentValidUntil,
											labelWidth: 60,
											margin: '0 0 0 20'
										}
									]


								},
								{
									xtype: 'bcMultiSelectorField',
									fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.field.CURRENTPROMOCODELIST1,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestProtocolDataOTOModel.metadata.currentPromoCodeList,
									readOnly: true,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
									multiSelector: {
										selectToolConfig: {
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
										}
									},
									height: 100
								},
								{
									xtype: 'bcTextArea',
									fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.field.CURRENTCOMMENT,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestProtocolDataOTOModel.metadata.currentComment,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									labelAlign: 'top',
									height: 100
								},
								{
									xtype: 'fieldcontainer',
									fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.field.CURRENTPROTOCOLBENEFITLIST,
									labelAlign: 'top',
									margin: '6 0 0 0',
									items: [
										{
											xtype: 'psafsProtocolBenefitGrid',
											permissionLevel: BC.EnumMetadata.permissionLevel.constants.DISABLED.name,
											bind: {
												benefitList: '{protocolData.currentProtocolBenefitList}'
											}
										}
									]
								}
							]
						},
						{
							xtype: 'component',
							style: 'border-right: 1px solid #d0d0d0',
							margin: '5 15',
							width: 2,
							height: '100%'
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							flex: 1,
							items: [
								{
									xtype: 'container',
									layout: 'hbox',
									items: [
										{
											xtype: 'bcDateField',
											fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.field.NEW_VALID_PERIOD,
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestProtocolDataOTOModel.metadata.validSince,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											bind: {
												maxValue: '{protocolData.maximalValidSince}',
												minValue: '{protocolData.minimalValidSince}',
											}
										},
										{
											xtype: 'bcDateField',
											fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.TILL,
											metadata: PSAFS.modelGen.protocol.request.ProtocolRequestProtocolDataOTOModel.metadata.validUntil,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											bind: {
												minValue: '{protocolData.validSince}'
											},
											labelWidth: 60,
											margin: '0 0 0 20'
										}
									]


								},
								{
									xtype: 'bcMultiSelectorField',
									fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.field.PROMOCODELIST,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestProtocolDataOTOModel.metadata.promoCodeList,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									mode: 'edit',
									multiSelector: {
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
										search: {
											xtype: 'psafsPromoCodeMultiSelectorSearch',
											bind: {
												store: '{searchPromoCodeStore}'
											},
											width: 500
										}
									},
									height: 100,
								},
								{
									xtype: 'bcTextArea',
									fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.field.COMMENT,
									metadata: PSAFS.modelGen.protocol.request.ProtocolRequestProtocolDataOTOModel.metadata.comment,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									labelAlign: 'top',
									height: 100
								},
								{
									xtype: 'fieldcontainer',
									fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.field.PROTOCOLBENEFITLIST,
									labelAlign: 'top',
									margin: '6 0 0 0',
									items: [
										{
											xtype: 'psafsProtocolBenefitGrid',
											permissionLevel: BC.EnumMetadata.permissionLevel.constants.ENABLED.name,
											availableBenefitListUrl: 'protocolRequest/readAvailableProtocolBenefitList.json',
											bind: {
												benefitList: '{protocolData.protocolBenefitList}',
												availableBenefitListExtraParams: '{availableProtocolBenefitListExtraParams}'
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
});