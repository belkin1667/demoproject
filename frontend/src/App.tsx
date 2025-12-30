import { ArrowRight, Link as LinkIcon, Send, ShieldCheck, Smartphone, Terminal } from 'lucide-react'

import { Button } from '@/components/ui/button'
import { Card, CardContent, CardDescription, CardFooter, CardHeader, CardTitle } from '@/components/ui/card'
import { Input } from '@/components/ui/input'
import { Label } from '@/components/ui/label'
import { Textarea } from '@/components/ui/textarea'

const setupSteps = [
  {
    title: 'Create your bot',
    description: 'Use @BotFather to enable Web App support and set a start parameter.',
    icon: ShieldCheck,
  },
  {
    title: 'Register the URL',
    description: 'Point the Web App URL to your Vite build or preview tunnel.',
    icon: LinkIcon,
  },
  {
    title: 'Bootstrap client',
    description: 'Load Telegram WebApp SDK, read initDataUnsafe, and hydrate UI state.',
    icon: Terminal,
  },
]

const quickActions = [
  { label: 'Telegram docs', href: 'https://core.telegram.org/bots/webapps#initializing-mini-apps' },
  { label: 'UI kit preview', href: 'https://ui.shadcn.com' },
  { label: 'Tailwind config', href: 'https://tailwindcss.com/docs/configuration' },
]

const payloadExample = `{
  "query_id": "AAGhx2kYAAAAAOHHahh_U4ZU",
  "user": {
    "id": 123456,
    "username": "demoproject_demo",
    "language_code": "en"
  },
  "start_param": "launch=miniapp",
  "auth_date": 1738212142
}`

function App() {
  return (
    <div className="min-h-screen bg-gradient-to-b from-background via-background to-accent/40 text-foreground">
      <div className="mx-auto flex max-w-6xl flex-col gap-10 px-4 py-12">
        <div className="flex flex-col gap-6 lg:flex-row lg:items-center lg:justify-between">
          <div className="space-y-4">
            <div className="inline-flex items-center gap-3 rounded-full bg-primary/10 px-3 py-1 text-xs font-semibold text-primary ring-1 ring-primary/20">
              <Smartphone className="h-4 w-4" />
              <span>Telegram Mini App starter</span>
              <span className="text-muted-foreground">Vite · Tailwind · shadcn/ui</span>
            </div>
            <div className="space-y-3">
              <h1 className="text-4xl font-bold tracking-tight sm:text-5xl">
                Ship a polished Mini App UI in minutes
              </h1>
              <p className="max-w-2xl text-lg text-muted-foreground">
                Prewired styling, tokens, and components that mirror Telegram&apos;s tone. Build your
                onboarding, payments, and bot flows without fighting the CSS.
              </p>
            </div>
            <div className="flex flex-wrap gap-3">
              <Button size="lg" asChild>
                <a href="https://core.telegram.org/bots/webapps" target="_blank" rel="noreferrer">
                  Open platform docs
                  <ArrowRight className="h-4 w-4" />
                </a>
              </Button>
              <Button size="lg" variant="outline" asChild>
                <a href="https://github.com/telegram-mini-apps" target="_blank" rel="noreferrer">
                  API samples
                </a>
              </Button>
            </div>
          </div>
          <Card className="w-full max-w-md border-primary/20 shadow-xl shadow-primary/10">
            <CardHeader className="pb-4">
              <CardTitle className="flex items-center gap-2">
                <Smartphone className="h-5 w-5 text-primary" />
                Mini App shell preview
              </CardTitle>
              <CardDescription>Blend this starter with your bot theme.</CardDescription>
            </CardHeader>
            <CardContent className="space-y-4">
              <div className="rounded-2xl border border-primary/20 bg-gradient-to-b from-primary/10 to-background p-6 shadow-inner shadow-primary/10">
                <div className="mb-4 flex items-center justify-between rounded-xl bg-background/70 px-3 py-2">
                  <div>
                    <p className="text-sm font-semibold">Demoproject Assistant</p>
                    <p className="text-xs text-muted-foreground">Online · replies instantly</p>
                  </div>
                  <div className="flex items-center gap-2 text-xs font-medium text-primary">
                    Live
                    <span className="relative flex h-2 w-2">
                      <span className="absolute inline-flex h-full w-full animate-ping rounded-full bg-primary/50" />
                      <span className="relative inline-flex h-2 w-2 rounded-full bg-primary" />
                    </span>
                  </div>
                </div>
                <div className="space-y-3 rounded-xl bg-white/80 p-4 text-sm shadow-sm backdrop-blur dark:bg-muted">
                  <p className="font-medium text-foreground">Welcome to your Mini App 👋</p>
                  <p className="text-muted-foreground">
                    Capture `initData`, request payments, and send results back to your bot in one
                    place.
                  </p>
                  <div className="flex flex-wrap gap-2">
                    <Button size="sm" className="bg-primary text-primary-foreground hover:bg-primary/90">
                      Continue
                    </Button>
                    <Button size="sm" variant="ghost">
                      Try a demo flow
                    </Button>
                  </div>
                </div>
              </div>
            </CardContent>
            <CardFooter className="justify-between text-sm text-muted-foreground">
              <span>Ready for Telegram Web Apps</span>
              <span className="font-semibold text-primary">Secure by default</span>
            </CardFooter>
          </Card>
        </div>

        <div className="grid gap-6 lg:grid-cols-[2fr_1fr]">
          <Card>
            <CardHeader>
              <CardTitle>Setup checklist</CardTitle>
              <CardDescription>Everything needed before you share a deep link.</CardDescription>
            </CardHeader>
            <CardContent className="grid gap-6 md:grid-cols-2">
              <div className="space-y-4">
                <div className="space-y-2">
                  <Label htmlFor="bot-name">Bot username</Label>
                  <Input id="bot-name" placeholder="@demoproject_assistant" />
                </div>
                <div className="space-y-2">
                  <Label htmlFor="start-param">Start parameter</Label>
                  <Input id="start-param" placeholder="launch=miniapp" />
                </div>
                <div className="space-y-2">
                  <Label htmlFor="webapp-url">Web App URL</Label>
                  <Input id="webapp-url" placeholder="https://your-domain.com/mini-app" />
                </div>
              </div>
              <div className="space-y-4">
                <div className="space-y-2">
                  <Label htmlFor="payload">Init payload (read-only)</Label>
                  <Textarea id="payload" value={payloadExample} readOnly className="h-[180px] font-mono" />
                </div>
                <div className="flex items-center justify-between rounded-lg bg-accent/60 px-4 py-3 text-sm">
                  <div>
                    <p className="font-semibold text-foreground">Deep link</p>
                    <p className="text-muted-foreground">https://t.me/demoproject_assistant/app?start=launch</p>
                  </div>
                  <Button size="sm" variant="outline">
                    Copy
                  </Button>
                </div>
              </div>
            </CardContent>
            <CardFooter className="flex flex-wrap gap-3">
              <Button>
                Push to Telegram
                <Send className="h-4 w-4" />
              </Button>
              <Button variant="ghost">Preview in Telegram Web</Button>
            </CardFooter>
          </Card>

          <Card>
            <CardHeader>
              <CardTitle>Quick links</CardTitle>
              <CardDescription>Read and test without leaving the starter.</CardDescription>
            </CardHeader>
            <CardContent className="space-y-4">
              {setupSteps.map(({ title, description, icon: Icon }) => (
                <div key={title} className="flex gap-3 rounded-lg border px-3 py-3">
                  <span className="mt-1 rounded-full bg-primary/10 p-2 text-primary ring-1 ring-primary/15">
                    <Icon className="h-4 w-4" />
                  </span>
                  <div className="space-y-1">
                    <p className="text-sm font-semibold">{title}</p>
                    <p className="text-sm text-muted-foreground">{description}</p>
                  </div>
                </div>
              ))}
            </CardContent>
            <CardFooter className="flex flex-wrap gap-3">
              {quickActions.map(({ label, href }) => (
                <Button key={label} asChild variant="outline" size="sm">
                  <a href={href} target="_blank" rel="noreferrer">
                    {label}
                  </a>
                </Button>
              ))}
            </CardFooter>
          </Card>
        </div>
      </div>
    </div>
  )
}

export default App
