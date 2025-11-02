/**
 * PSAFS HtmlEditorField customization
 *
 * @author petr.darbujan
 * @since 27.09.2022
 */
Ext.define('PSAFS.component.HtmlEditorField', {
	extend: 'Ext.form.field.HtmlEditor',
	alias: 'widget.psafsHtmlEditorField',

	requires: [
		'BC.utils.BehaviorUtils'
	],

	enableFont: false,
	enableAlignments: false,
	enableFontSize: false,
	enableColors: false,
	enableLinks: false,
	enableSourceEdit: false,

	height: 300,
	width: 800,

	modeBehavior: BC.utils.BehaviorUtils.createModeBehavior(BC.utils.BehaviorUtils.behaviors.READ_ONLY, BC.utils.BehaviorUtils.behaviors.ENABLED, BC.utils.BehaviorUtils.behaviors.ENABLED),

	listeners: {
		aftersetmode: function (htmleditor, mode) {
			(mode === BC.utils.BehaviorUtils.modes.view)
				? htmleditor.setHeight(300)
				: htmleditor.setHeight(346);

			htmleditor.getToolbar().setHidden(mode === BC.utils.BehaviorUtils.modes.view);
			htmleditor.getToolbar().setStyle('background-color: white;')
		}
	}

});