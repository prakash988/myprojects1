/**
 * TODO - add description
 *
 * @author petr.darbujan
 * @since 30.11.2018
 */
Ext.define('SDSC.view.test.TestHomeView', {
	extend: 'Ext.Container',
	alias: 'widget.sdscTestHomeView',

	requires: [
		'Ext.field.Display',
		'Ext.field.Text'
	],


	items: [
		{
			xtype: 'textfield',
			label: 'My old label',
			bind: {
				label: '{userName}'
			}
		},
		{
			xtype: 'displayfield',
			label: 'Displayfield',
			bind: {
				value: '{userName}'
			}

		},

		{
			xtype: 'button',
			text: 'Click me',
			handler: function (button) {
				button.setBind({ text: 'I am {userName}!' });
			}

		}

		/* include child components here */
	]
});