/**
 * Faw Email - Html Editor Field
 * - It adds the "dynamicField" toolbar item
 *
 * @author petr.darbujan
 * @since 04.10.2022
 */
Ext.define('PSAFS.view.admin.email.emailTemplateConfiguration.detail.EmailHtmlEditorField', {
	extend: 'PSAFS.component.HtmlEditorField',
	alias: 'widget.psafsEmailHtmlEditorField',

	requires: [
		'PSAFS.i18n'
	],


	getToolbarCfg: function () {
		const me = this;

		function btn(id, toggle, handler) {
			return Ext.merge({
				itemId: id,
				scope: me,
				disabled: true,
				iconCls: 'far fa-brackets-curly',
				tooltip: PSAFS.i18n.text.admin.financialApproval.emailConfiguration.detail.FawEmailHtmlEditorField.tool.DYNAMIC_FIELD,
				tabIndex: -1,
				menu: {
					plain: true,
					items: []
				}
			}, me.buttonDefaults);
		}

		const toolbarCfg = this.callParent(arguments);

		const button = btn('dynamicField'),
			c = PSAFS.EnumMetadata.system.EmailTemplateDynamicField.constants;

		for (const cKey in c) {
			button.menu.items.push({
				text: c[cKey].name,
				fieldCode: c[cKey].fieldCode,
				handler: function (button) {
					me.relayCmd('insertText', button.fieldCode);
				}
			});
		}

		toolbarCfg.items.push(button);

		return toolbarCfg;
	}

});