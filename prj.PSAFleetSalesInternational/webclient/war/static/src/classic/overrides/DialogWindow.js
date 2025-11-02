/**
 * TODO - add description
 *
 * @author petr.darbujan
 * @since 20.09.2019
 */
Ext.define('PSAFS.overrides.DialogWindow', {
	override: 'BC.component.DialogWindow',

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