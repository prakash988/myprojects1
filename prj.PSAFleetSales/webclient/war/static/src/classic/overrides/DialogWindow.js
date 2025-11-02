/**
 * TODO - add description
 *
 * @author petr.darbujan
 * @since 20.09.2019
 */
Ext.define('PSAFS.overrides.DialogWindow', {
	override: 'BC.component.DialogWindow',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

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
		var dockedItems = this.getDockedItems(),
			toolBarUI = this.getToolBarUI();

		dockedItems.forEach(function (item) {
			item.addCls(toolBarUI)
		});

		if (this.getUseDefaultPadding()){
			this.addCls('form-dialog-default-padding');
		}
	},

	getToolBarUI: function () {
		// use ternary operator to check if viewModel exist before reading data from it. Otherwise it may fail during build
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('tab-bar-', mandantContext);
	}
});