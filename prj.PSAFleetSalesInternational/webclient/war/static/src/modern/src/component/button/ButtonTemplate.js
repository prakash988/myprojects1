/**
 * Button Template
 *
 * @author bretislav.kindl
 * @since 12.08.2022
 */
Ext.define('PSAFS.component.button.ButtonTemplate', {
	extend: 'Ext.Button',
	alias: 'widget.psafsButtonTemplate',

	ui: 'basic-template',
	iconAlign: 'right',
	height: 55,
	margin: 5,
	tpl: new Ext.Template([
			'<span class="text-wrap">{text}</span><span class="icon-outer-wrap"><i class="fa fa-caret-right"></i></span>'
		]),

});