function toggleMenu(){document.getElementById('navLinks')?.classList.toggle('open')}
document.addEventListener('DOMContentLoaded',()=>{
 const lab=document.getElementById('labSelect'),system=document.getElementById('systemSelect');
 if(lab&&system){const options=[...system.options];const filter=()=>{const id=lab.value;system.value='';options.forEach((o,i)=>{if(i===0)return;o.hidden=!!id&&o.dataset.lab!==id})};lab.addEventListener('change',filter);filter()}
 document.querySelectorAll('.alert').forEach(a=>setTimeout(()=>{a.style.opacity='0';a.style.transition='opacity .4s'},4500));

 const loadingText=(label)=>{
  const value=label.toLowerCase();
  if(value.includes('sign in'))return 'Signing in…'; if(value.includes('sign out'))return 'Signing out…';
  if(value.includes('create'))return 'Creating…'; if(value.includes('add'))return 'Adding…'; if(value.includes('save'))return 'Saving…';
  if(value.includes('delete'))return 'Deleting…'; if(value.includes('enable')||value.includes('disable')||value.includes('update'))return 'Updating…';
  if(value.includes('send'))return 'Sending…'; if(value.includes('submit')||value.includes('report'))return 'Submitting…'; return 'Processing…';
 };
 const startLoading=(element,text)=>{if(!element||element.classList.contains('is-loading'))return;element.dataset.originalHtml=element.innerHTML;element.classList.add('is-loading');element.setAttribute('aria-busy','true');element.innerHTML=`<span class="btn-spinner" aria-hidden="true"></span><span>${text}</span>`;};
 document.querySelectorAll('form').forEach(form=>form.addEventListener('submit',event=>{if(form.dataset.submitting==='true'){event.preventDefault();return;}if(!form.checkValidity())return;form.dataset.submitting='true';const button=event.submitter||form.querySelector('button[type="submit"],input[type="submit"]');if(button){startLoading(button,button.dataset.loadingText||loadingText(button.textContent||button.value||''));button.disabled=true;}form.querySelectorAll('button[type="submit"]').forEach(item=>{if(item!==button)item.disabled=true;});}));
 document.querySelectorAll('a.btn').forEach(link=>link.addEventListener('click',()=>{if(link.target==='_blank'||link.getAttribute('href')?.startsWith('#'))return;startLoading(link,link.dataset.loadingText||'Opening…');}));
 document.querySelectorAll('.btn,.table-link,.quick-links a,.issue-row').forEach(element=>element.addEventListener('pointerdown',event=>{const circle=document.createElement('span');circle.className='click-ripple';const box=element.getBoundingClientRect();circle.style.left=`${event.clientX-box.left}px`;circle.style.top=`${event.clientY-box.top}px`;element.appendChild(circle);setTimeout(()=>circle.remove(),550);}));
});
window.addEventListener('pageshow',()=>{document.querySelectorAll('form[data-submitting]').forEach(form=>delete form.dataset.submitting);document.querySelectorAll('.is-loading').forEach(element=>{if(element.dataset.originalHtml)element.innerHTML=element.dataset.originalHtml;element.classList.remove('is-loading');element.removeAttribute('aria-busy');element.disabled=false;});});
