/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 25.05.2018
 */
Ext.define('PSAFS.overrides.FormDialogWindow', {
	override: 'BC.component.FormDialogWindow',

	config: {
		useDefaultPadding: false
	},

	initComponent: function () {

		// temporary solution for different dialog header font size
		// when title is set through binding it has different properties than title set through config property
		// empty string seems to be enough for title to be correctly initialized
		this.title =  this.title || ' ';

		this.addCls('form-dialog-window');

		this.callParent(arguments);

		if (this.getUseDefaultPadding()){
			this.addCls('form-dialog-default-padding');
		}
	}
});