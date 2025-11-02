/**
 * EmailSupportTypeCombo
 *
 * @author Sreeraj Rajappan
 * @since 12-02-2018
 */
Ext.define('PSAFS.view.common.component.EmailSupportTypeCombo', {
    extend: 'BC.component.form.KeyValueCombo',
	alias: 'widget.psafsEmailSupportTypeCombo',

	requires: [
		'PSAFS.EnumMetadata'
	],

	initComponent : function() {

		var template = Ext.String.format(
			'<tpl for="."><tpl if="this.isAllowedType({1})"><div class="x-boundlist-item">{{0}}</div><tpl else><p style="margin-left: 8px">{{0}}</p></tpl></tpl>',
			this.displayField, this.valueField);

		this.tpl = new Ext.XTemplate(template, {
			isAllowedType : function(valueId) {
				return PSAFS.EnumMetadata.common.EmailSupportType.constants.SUPPORT_VIA_EMAIL_CONFIRMED.name !== valueId;
			}
		});

		this.callParent();
	}
});