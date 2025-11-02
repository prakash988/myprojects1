/**
 * Promo Code Detail Dialog
 *
 * @author Vivek.gn
 * @since 17-09-2020
 */
Ext.define('PSAFS.view.protocol.promoCode.PromoCodeDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsPromoCodeDetailDialog',

	requires: [
		'BC.component.Button',
		'BC.component.DialogWindow',
		'BC.component.form.ComboBox',
		'BC.component.form.DateField',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.component.multiselector.MultiSelectorField',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel',
		'PSAFS.modelGen.protocol.promocode.PromoCodeHistoryItemOTOModel',
		'PSAFS.modelGen.protocol.promocode.PromoCodeSubSubChannelOTOModel'
	],

	useDefaultPadding: true,

	width: 560,
	maxHeight: 600,
	minHeight: 250,
	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	validateOnShow: true,
	autoForceMode: true,

	bind: {
		mode: '{detailDialogMode}',
		title: PSAFS.i18n.text.PROMO_CODES + '{modeTitle}'
	},

	lazyItems: [{
		xtype: 'bcDialogWindow',
		lazyConfigName: 'historyDialog',
		title: PSAFS.i18n.text.common.title.HISTORY,
		closable: true,
		closeAction: 'hide',
		modal: true,
		resizable: true,
		layout: 'fit',
		items: [
			{
				xtype: 'bcGridPanel',
				gridConfig: null,
				autoScroll: true,
				scrollable: true,
				height: '100%',
				//height: 400,
				width: 980,
				bind: {
					store: '{historyStore}'
				},
				sortableColumns: false,
				columns: function () {

					const metaData = PSAFS.modelGen.protocol.promocode.PromoCodeHistoryItemOTOModel.metadata,
						getCol = BC.utils.ClassicGridUtils.getColumnByType;

					return [
						getCol({
							text: PSAFS.i18n.text.PROMO_CODE,
							tooltip: PSAFS.i18n.text.PROMO_CODE,
							metadata: metaData.promoCode,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.NAME,
							tooltip: PSAFS.i18n.text.DESCRIPTIVE_NAME,
							metadata: metaData.promoCodeName,
							cellTooltip: true,
							flex: 1
						}),
						getCol({
							text: PSAFS.i18n.text.GROUP,
							tooltip: PSAFS.i18n.text.GROUPING_FOR_REPORTING_ON_INTERNATIONAL_LEVEL,
							metadata: metaData.promoCodeGroupName,
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.news.field.label.VALIDSINCE,
							tooltip: PSAFS.i18n.text.news.field.label.VALIDSINCE,
							metadata: metaData.validSince,
							cellTooltip: true,
							width: 110
						}),
						getCol({
							text: PSAFS.i18n.text.news.field.label.VALIDUNTIL,
							tooltip: PSAFS.i18n.text.news.field.label.VALIDUNTIL,
							metadata: metaData.validUntil,
							cellTooltip: true,
							width: 110
						}),
						getCol({
							text: PSAFS.i18n.text.CHANGE_DATE,
							tooltip: PSAFS.i18n.text.CHANGE_DATE,
							metadata: metaData.changedAt,
							cellTooltip: true,
							width: 120
						}),
						getCol({
							text: PSAFS.i18n.text.CHANGE_USER,
							tooltip: PSAFS.i18n.text.CHANGE_USER,
							metadata: metaData.changedByUserName,
							cellTooltip: true,
							width: 130
						})
					]
				}()
			}
		]
	}
	],

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'promoCodeDetailData',
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onPromoCodeDelete',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					modeBehavior: '{promoCodeDeletePermission}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonDetail({
				text: PSAFS.i18n.text.common.title.HISTORY,
				handler: 'onHistory',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),
			PSAFS.component.Button.createButtonEdit({
				handler: 'onPromoCodeEditClick',
				bind: {
					modeBehavior: '{promoCodeModificationPermission}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onPromoCodeSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				disabled: true,
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onPromoCodeCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onPromoCodeDetailDialogClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			margin: '5 0 0 0',
			labelWidth: 160
		},
		items: [
			{
				xtype: 'bcLocalizedEnumCombo',
				enumName: PSAFS.EnumMetadata.system.DataOriginType.systemName,
				fieldLabel: PSAFS.i18n.text.common.field.label.ORIGINTYPE,
				iconMapper: PSAFS.IconClassMap,
				width: 390,
				metadata: PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.originType,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.MARKET,
				metadata: PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.market,
				forceSelection: true,
				minChars: 3,
				width: 390,
				allowBlank: false,
				editable: false,
				queryParam: 'query',
				defaultBindProperty: 'selection',
				bind: {
					store: '{marketStore}',
					modeBehavior: '{marketFieldModeBehavior}'
				},
				listeners: {
					change: 'onMarketSelect'
				},
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.BRAND,
				metadata: PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.mandant,
				forceSelection: true,
				editable: false,
				minChars: 3,
				width: 390,
				allowBlank: false,
				queryCaching: false,
				queryParam: 'query',
				defaultBindProperty: 'selection',
				reference: 'mandantCombo',
				bind: {
					store: '{mandantStore}',
					modeBehavior: '{mandantFieldModeBehavior}'
				},
				listeners: {
					change: 'validatePromoCodeAttributes'
				}
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.PROMO_CODE,
				metadata: PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.promoCode,
				bind: {
					modeBehavior: '{promoCodeFieldModeBehavior}'
				},
				listeners: {
					change: 'validatePromoCodeAttributes'
				}
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.NAME,
				metadata: PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.promoCodeName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				listeners: {
					change: 'validatePromoCodeAttributes'
				}
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.GROUP,
				metadata: PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.promoCodeGroup,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				editable: true,
				forceSelection: true,
				minChars: 3,
				width: 390,
				queryParam: 'query',
				defaultBindProperty: 'selection',
				bind: {
					store: '{promoCodeGroupStore}',
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.news.field.label.VALIDSINCE,
				metadata: PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.validSince,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					modeBehavior: '{validSinceFieldModeBehavior}',
					minValue: '{promoCodeDetailData.minimalValidSince}',
					maxValue: '{promoCodeDetailData.maximalValidSince}',
				},
				listeners: {
					change: 'validatePromoCodeAttributes'
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.news.field.label.VALIDUNTIL,
				metadata: PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.validUntil,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					modeBehavior: '{validUntilFieldModeBehavior}',
					minValue: '{promoCodeDetailData.minimalValidUntil}',
					maxValue: '{promoCodeDetailData.maximalValidUntil}'
				},
				listeners: {
					change: 'validatePromoCodeAttributes'
				}
			},
			{
				xtype: 'bcMultiSelectorField',
				fieldLabel: PSAFS.i18n.text.protocol.promoCode.PromoCodeDetailDialog.SUBSUBCHANNELLIST,
				metadata: PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.subSubChannelList,
				bind: {
					permissionLevel: '{promoCodeDetailData.' + PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.subSubChannelListFieldPermissionLevel.name + '}'
				},
				listeners: {
					change: 'onSubSubChannelListChange'
				},
				margin: '5 0 0 0',
				multiSelector: {

					columns: {
						items: [
							{
								dataIndex: "text",
								flex: 1,
								renderer: function (value, metaData, record){
									if(!record.get(PSAFS.modelGen.protocol.promocode.PromoCodeSubSubChannelOTOModel.metadata.active.name)){
										metaData.tdStyle = 'color: red';
									}
									return value;
								}
							}
						]
					},
					reloadSearchStoreOnPopupExpand: true,
					selectToolConfig: BC.component.Button.createButtonChoose({
						formLine: true,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
					}),
					search: {
						field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
						bind: {
							store: '{availableSubSubChannelListStore}'
						},
						width: 260
					},
					height: 150,
					maxHeight: 250
				}

			}
		]
	}
});