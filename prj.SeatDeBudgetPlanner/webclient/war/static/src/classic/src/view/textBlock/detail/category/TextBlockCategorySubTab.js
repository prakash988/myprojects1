/**
 * TocCategory Slave Tab - uses sdbpTextBlockDetail MVC
 *
 * @author ilja.meleskevic
 * @since 10/10/2023
 */
Ext.define('SDBP.view.textBlock.detail.category.TextBlockCategorySubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpTextBlockCategorySubTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.HBox',
		'SDBP.component.HtmlEditorField',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel'
	],

	title: SDBP.i18n.text.view.textBlock.detail.category.TextBlockCategorySubTab.TITLE,

	modeHolder: true,
	bind: {
		mode: '{tabMode}'
	},

	layout: {
		type: 'hbox',
	},

	items: [
		{
			xtype: 'bcKeyValueCombo',
			fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.KEYWORD1,
			metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.tocCategory,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
			forceSelection: true,
			labelAlign: 'top',
			allowBlank: false,
			width: 220,
			bind: {
				store: '{keywordStore}',
				permissionLevel: '{textBlockData.' + SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.tocCategoryFieldPermissionLevel.name + '}',
			}
		},
		{
			xtype: 'sdbpHtmlEditorField',
			fieldLabel: SDBP.i18n.text.view.textblock.detail.TextBlockDetail.header.FORMATTEDTEXT,
			metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.formattedText,
			permissionLevel: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.formattedTextFieldPermissionLevel,
			name: 'formattedText',
			labelAlign: 'top',
			margin: '0 0 0 16'
		},
		{
			xtype: 'bcCheckBox',
			boxLabel: SDBP.i18n.text.view.textBlock.detail.category.TextBlockCategorySubTab.field.IMPORTANT,
			metadata: SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.important,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
			margin: '0 0 0 16',
			bind: {
				permissionLevel: '{textBlockData.' + SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.isImportantFieldPermissionLevel.name + '}'
			}
		}
	]
});